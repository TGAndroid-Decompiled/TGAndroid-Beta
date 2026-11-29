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
public final class bu implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public bu(q74 q74Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 8;
        this.d = q74Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run() {
        int i;
        mic micVar;
        byte b = this.a;
        int i2 = 2;
        int i3 = 0;
        int i4 = this.c;
        int i5 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                mw0 mw0Var = (mw0) obj;
                while (i3 < i5 - i4) {
                    mw0Var.goBack();
                    i3++;
                }
                return;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", aec.h(i5).e());
                bundle.putInt("message_id", i4);
                ((e) obj).presentFragment(new zv1(bundle));
                return;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (hm.L(44.0f) * i5) - (i4 / 2)));
                return;
            case 3:
                td2 td2Var = (td2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences = ye7.t1(i4).X3;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                td2Var.t(i5);
                return;
            case 4:
                md2 md2Var = (md2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences2 = ye7.t1(i4).X3;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                md2Var.a(Integer.valueOf(i5));
                return;
            case 5:
                ((ConnectionsManager) obj).lambda$discardConnection$0(i5, i4);
                return;
            case 6:
                ym3 ym3Var = (ym3) obj;
                try {
                    SQLiteCursor queryFinalized = nh7.a0(i5).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    zj6 zj6Var = new zj6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (fh3.B(longValue)) {
                            if (i4 == 0 || i4 == 3) {
                                int i6 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i6))) {
                                    arrayList3.add(Integer.valueOf(i6));
                                    i = i2;
                                    ?? obj2 = new Object();
                                    obj2.c = longValue;
                                    obj2.b = queryFinalized.intValue(1);
                                    arrayList4.add(obj2);
                                    zj6Var.k(obj2.c, obj2);
                                }
                            }
                            i = i2;
                        } else if (fh3.D(longValue)) {
                            if (i4 != i2 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                i = i2;
                                ?? obj22 = new Object();
                                obj22.c = longValue;
                                obj22.b = queryFinalized.intValue(1);
                                arrayList4.add(obj22);
                                zj6Var.k(obj22.c, obj22);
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
                                zj6Var.k(obj222.c, obj222);
                            }
                        }
                        i2 = i;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        nh7.a0(i5).V(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                            zm3 zm3Var = (zm3) zj6Var.f(fh3.E(((TLRPC.EncryptedChat) arrayList6.get(i7)).id));
                            if (zm3Var != null) {
                                zm3Var.a = (TLObject) arrayList6.get(i7);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        nh7.a0(i5).R(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList7.get(i8);
                            long j2 = -chat.id;
                            if (chat.migrated_to != null) {
                                zm3 zm3Var2 = (zm3) zj6Var.f(j2);
                                zj6Var.l(j2);
                                if (zm3Var2 != null) {
                                    arrayList4.remove(zm3Var2);
                                }
                            } else {
                                zm3 zm3Var3 = (zm3) zj6Var.f(j2);
                                if (zm3Var3 != null) {
                                    zm3Var3.a = chat;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        nh7.a0(i5).m0(arrayList, arrayList5, false);
                        while (i3 < arrayList5.size()) {
                            TLRPC.User user = (TLRPC.User) arrayList5.get(i3);
                            zm3 zm3Var4 = (zm3) zj6Var.f(user.id);
                            if (zm3Var4 != null) {
                                zm3Var4.a = user;
                            }
                            i3++;
                        }
                    }
                    Collections.sort(arrayList4, new k13((byte) 13));
                    hm.c3(new iw2(ym3Var, arrayList4, zj6Var, (byte) 9));
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 7:
                v74 v74Var = (v74) obj;
                v74Var.m.e(24, new mm0(i5, i4, (byte) 2));
                v74Var.m1(2, 14, new lpa(i5, i4));
                return;
            case 8:
                ((q74) obj).a.f1(i5, i4);
                return;
            case 9:
                dc6 dc6Var = (dc6) obj;
                if (dc6Var.d != i5 || dc6Var.e != i4) {
                    dc6Var.d = i5;
                    dc6Var.e = i4;
                    dc6Var.requestLayout();
                    ((xb6) dc6Var.a.b).n = 0L;
                    return;
                }
                return;
            case 10:
                MediaController mediaController = (MediaController) ((ee) obj).c;
                if (i5 == mediaController.l0 && i4 == 4 && (micVar = mediaController.k0) != null) {
                    try {
                        micVar.l0();
                        mediaController.k0 = null;
                        return;
                    } catch (Exception e2) {
                        fd4.g(e2, true);
                        return;
                    }
                }
                return;
            case 11:
                ((iu6) obj).Z[i5] = i4;
                return;
            case 12:
                n77 n77Var = (n77) ((fv) obj).g3;
                View b2 = n77Var.b();
                fv fvVar = n77Var.f;
                if (b2 != null) {
                    int top = b2.getTop() + i5;
                    int top2 = b2.getTop() + i4;
                    int i9 = top2 - top;
                    int paddingTop = fvVar.getPaddingTop();
                    int height = fvVar.getHeight() - fvVar.getPaddingBottom();
                    if (i9 <= height - paddingTop) {
                        top = (top + top2) / 2;
                        paddingTop = (paddingTop + height) / 2;
                    }
                    int i10 = top - paddingTop;
                    if (i10 < 0) {
                        fvVar.scrollBy(0, i10);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                PushListenerController.lambda$sendRegistrationToServer$0(i5, i4, (String) obj);
                return;
            case 14:
                ((SurfaceTextureHelper) obj).lambda$setTextureSize$2(i5, i4);
                return;
            case 15:
                SurfaceViewRenderer.a((SurfaceViewRenderer) obj, i5, i4);
                return;
            case 16:
                cqb cqbVar = (cqb) obj;
                cqbVar.J = null;
                cqbVar.e = i5;
                cqbVar.f = i4;
                cqbVar.g();
                cqbVar.requestLayout();
                return;
            case 17:
                VoIPGroupNotification.d((Context) obj, i5, i4);
                return;
            default:
                ((VoIPService) obj).lambda$initiateActualEncryptedCall$83(i5, i4);
                return;
        }
    }

    public bu(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public bu(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}
