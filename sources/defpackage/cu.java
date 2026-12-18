package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.SurfaceViewRenderer;
public final class cu implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public cu(pc4 pc4Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 8;
        this.d = pc4Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run() {
        int i;
        b0d b0dVar;
        byte b = this.a;
        int i2 = 2;
        int i3 = 0;
        int i4 = this.c;
        int i5 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ix0 ix0Var = (ix0) obj;
                while (i3 < i5 - i4) {
                    ix0Var.goBack();
                    i3++;
                }
                return;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", ztc.h(i5).e());
                bundle.putInt("message_id", i4);
                ((e) obj).presentFragment(new zw1(bundle));
                return;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (cm.M(44.0f) * i5) - (i4 / 2)));
                return;
            case 3:
                tf2 tf2Var = (tf2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences = ep7.s1(i4).c4;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                tf2Var.B(i5);
                return;
            case 4:
                nf2 nf2Var = (nf2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences2 = ep7.s1(i4).c4;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                nf2Var.a(Integer.valueOf(i5));
                return;
            case 5:
                ((ConnectionsManager) obj).lambda$discardConnection$0(i5, i4);
                return;
            case 6:
                yq3 yq3Var = (yq3) obj;
                try {
                    SQLiteCursor queryFinalized = sr7.a0(i5).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    cu6 cu6Var = new cu6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (gl3.B(longValue)) {
                            if (i4 == 0 || i4 == 3) {
                                int i6 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i6))) {
                                    arrayList3.add(Integer.valueOf(i6));
                                    i = i2;
                                    ?? obj2 = new Object();
                                    obj2.c = longValue;
                                    obj2.b = queryFinalized.intValue(1);
                                    arrayList4.add(obj2);
                                    cu6Var.k(obj2.c, obj2);
                                }
                            }
                            i = i2;
                        } else if (gl3.D(longValue)) {
                            if (i4 != i2 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                i = i2;
                                ?? obj22 = new Object();
                                obj22.c = longValue;
                                obj22.b = queryFinalized.intValue(1);
                                arrayList4.add(obj22);
                                cu6Var.k(obj22.c, obj22);
                            }
                            i = i2;
                        } else {
                            long j = -longValue;
                            i = i2;
                            if (!arrayList2.contains(Long.valueOf(j))) {
                                arrayList2.add(Long.valueOf(j));
                                ?? obj222 = new Object();
                                obj222.c = longValue;
                                obj222.b = queryFinalized.intValue(1);
                                arrayList4.add(obj222);
                                cu6Var.k(obj222.c, obj222);
                            }
                        }
                        i2 = i;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        sr7.a0(i5).V(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                            zq3 zq3Var = (zq3) cu6Var.f(gl3.E(((TLRPC.EncryptedChat) arrayList6.get(i7)).id));
                            if (zq3Var != null) {
                                zq3Var.a = (TLObject) arrayList6.get(i7);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        sr7.a0(i5).R(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList7.get(i8);
                            long j2 = -chat.id;
                            if (chat.migrated_to != null) {
                                zq3 zq3Var2 = (zq3) cu6Var.f(j2);
                                cu6Var.l(j2);
                                if (zq3Var2 != null) {
                                    arrayList4.remove(zq3Var2);
                                }
                            } else {
                                zq3 zq3Var3 = (zq3) cu6Var.f(j2);
                                if (zq3Var3 != null) {
                                    zq3Var3.a = chat;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        sr7.a0(i5).m0(arrayList, arrayList5, false);
                        while (i3 < arrayList5.size()) {
                            TLRPC.User user = (TLRPC.User) arrayList5.get(i3);
                            zq3 zq3Var4 = (zq3) cu6Var.f(user.id);
                            if (zq3Var4 != null) {
                                zq3Var4.a = user;
                            }
                            i3++;
                        }
                    }
                    Collections.sort(arrayList4, new a43((byte) 13));
                    cm.f3(new l43(yq3Var, arrayList4, cu6Var, (byte) 6));
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 7:
                vc4 vc4Var = (vc4) obj;
                vc4Var.m.e(24, new ln0(i5, i4, (byte) 2));
                vc4Var.n1(2, 14, new h4b(i5, i4));
                return;
            case 8:
                ((pc4) obj).a.g1(i5, i4);
                return;
            case 9:
                dm6 dm6Var = (dm6) obj;
                if (dm6Var.d != i5 || dm6Var.e != i4) {
                    dm6Var.d = i5;
                    dm6Var.e = i4;
                    dm6Var.requestLayout();
                    ((xl6) dm6Var.a.b).n = 0L;
                    return;
                }
                return;
            case 10:
                MediaController mediaController = (MediaController) ((rd) obj).c;
                if (i5 == mediaController.o0 && i4 == 4 && (b0dVar = mediaController.n0) != null) {
                    try {
                        b0dVar.l0();
                        mediaController.n0 = null;
                        return;
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                        return;
                    }
                }
                return;
            case 11:
                ((l47) obj).c0[i5] = i4;
                return;
            case 12:
                ph7 ph7Var = (ph7) ((ev) obj).k3;
                View b2 = ph7Var.b();
                ev evVar = ph7Var.f;
                if (b2 != null) {
                    int top = b2.getTop() + i5;
                    int top2 = b2.getTop() + i4;
                    int i9 = top2 - top;
                    int paddingTop = evVar.getPaddingTop();
                    int height = evVar.getHeight() - evVar.getPaddingBottom();
                    if (i9 <= height - paddingTop) {
                        top = (top + top2) / 2;
                        paddingTop = (paddingTop + height) / 2;
                    }
                    int i10 = top - paddingTop;
                    if (i10 < 0) {
                        evVar.scrollBy(0, i10);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ((uv7) ((hn4) obj).b).d.g(i5, i4);
                return;
            case 14:
                PushListenerController.lambda$sendRegistrationToServer$0(i5, i4, (String) obj);
                return;
            case 15:
                ((v3b) ((mk2) obj).c).d.g(i5, i4);
                return;
            case 16:
                ((ppb) obj).g(i5 + 1, i4 + 1);
                return;
            case 17:
                ((SurfaceTextureHelper) obj).lambda$setTextureSize$2(i5, i4);
                return;
            case 18:
                SurfaceViewRenderer.a((SurfaceViewRenderer) obj, i5, i4);
                return;
            case 19:
                l5c l5cVar = (l5c) obj;
                l5cVar.M = null;
                l5cVar.e = i5;
                l5cVar.f = i4;
                l5cVar.g();
                l5cVar.requestLayout();
                return;
            case 20:
                VoIPGroupNotification.d((Context) obj, i5, i4);
                return;
            default:
                ((VoIPService) obj).lambda$initiateActualEncryptedCall$83(i5, i4);
                return;
        }
    }

    public cu(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public cu(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}
