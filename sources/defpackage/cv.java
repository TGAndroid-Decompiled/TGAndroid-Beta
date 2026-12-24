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
public final class cv implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public cv(ud4 ud4Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 8;
        this.d = ud4Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run() {
        int i;
        m2d m2dVar;
        byte b = this.a;
        int i2 = 2;
        int i3 = 0;
        int i4 = this.c;
        int i5 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                hy0 hy0Var = (hy0) obj;
                while (i3 < i5 - i4) {
                    hy0Var.goBack();
                    i3++;
                }
                return;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", hwc.h(i5).e());
                bundle.putInt("message_id", i4);
                ((e) obj).presentFragment(new yx1(bundle));
                return;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (cn.M(44.0f) * i5) - (i4 / 2)));
                return;
            case 3:
                xg2 xg2Var = (xg2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences = pq7.v1(i4).c4;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                xg2Var.x(i5);
                return;
            case 4:
                rg2 rg2Var = (rg2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences2 = pq7.v1(i4).c4;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                rg2Var.a(Integer.valueOf(i5));
                return;
            case 5:
                ((ConnectionsManager) obj).lambda$discardConnection$0(i5, i4);
                return;
            case 6:
                cs3 cs3Var = (cs3) obj;
                try {
                    SQLiteCursor queryFinalized = et7.a0(i5).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    mv6 mv6Var = new mv6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (km3.B(longValue)) {
                            if (i4 == 0 || i4 == 3) {
                                int i6 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i6))) {
                                    arrayList3.add(Integer.valueOf(i6));
                                    i = i2;
                                    ?? obj2 = new Object();
                                    obj2.c = longValue;
                                    obj2.b = queryFinalized.intValue(1);
                                    arrayList4.add(obj2);
                                    mv6Var.k(obj2.c, obj2);
                                }
                            }
                            i = i2;
                        } else if (km3.D(longValue)) {
                            if (i4 != i2 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                i = i2;
                                ?? obj22 = new Object();
                                obj22.c = longValue;
                                obj22.b = queryFinalized.intValue(1);
                                arrayList4.add(obj22);
                                mv6Var.k(obj22.c, obj22);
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
                                mv6Var.k(obj222.c, obj222);
                            }
                        }
                        i2 = i;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        et7.a0(i5).V(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                            ds3 ds3Var = (ds3) mv6Var.f(km3.E(((TLRPC.EncryptedChat) arrayList6.get(i7)).id));
                            if (ds3Var != null) {
                                ds3Var.a = (TLObject) arrayList6.get(i7);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        et7.a0(i5).R(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList7.get(i8);
                            long j2 = -chat.id;
                            if (chat.migrated_to != null) {
                                ds3 ds3Var2 = (ds3) mv6Var.f(j2);
                                mv6Var.l(j2);
                                if (ds3Var2 != null) {
                                    arrayList4.remove(ds3Var2);
                                }
                            } else {
                                ds3 ds3Var3 = (ds3) mv6Var.f(j2);
                                if (ds3Var3 != null) {
                                    ds3Var3.a = chat;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        et7.a0(i5).m0(arrayList, arrayList5, false);
                        while (i3 < arrayList5.size()) {
                            TLRPC.User user = (TLRPC.User) arrayList5.get(i3);
                            ds3 ds3Var4 = (ds3) mv6Var.f(user.id);
                            if (ds3Var4 != null) {
                                ds3Var4.a = user;
                            }
                            i3++;
                        }
                    }
                    Collections.sort(arrayList4, new d53((byte) 13));
                    cn.g3(new x33(cs3Var, arrayList4, mv6Var, (byte) 7));
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 7:
                ae4 ae4Var = (ae4) obj;
                ae4Var.m.e(24, new lo0(i5, i4, (byte) 2));
                ae4Var.n1(2, 14, new d6b(i5, i4));
                return;
            case 8:
                ((ud4) obj).a.g1(i5, i4);
                return;
            case 9:
                mn6 mn6Var = (mn6) obj;
                if (mn6Var.d != i5 || mn6Var.e != i4) {
                    mn6Var.d = i5;
                    mn6Var.e = i4;
                    mn6Var.requestLayout();
                    ((gn6) mn6Var.a.b).n = 0L;
                    return;
                }
                return;
            case 10:
                MediaController mediaController = (MediaController) ((re) obj).c;
                if (i5 == mediaController.o0 && i4 == 4 && (m2dVar = mediaController.n0) != null) {
                    try {
                        m2dVar.l0();
                        mediaController.n0 = null;
                        return;
                    } catch (Exception e2) {
                        tk4.g(e2, true);
                        return;
                    }
                }
                return;
            case 11:
                ((x57) obj).c0[i5] = i4;
                return;
            case 12:
                aj7 aj7Var = (aj7) ((ew) obj).j3;
                View b2 = aj7Var.b();
                ew ewVar = aj7Var.f;
                if (b2 != null) {
                    int top = b2.getTop() + i5;
                    int top2 = b2.getTop() + i4;
                    int i9 = top2 - top;
                    int paddingTop = ewVar.getPaddingTop();
                    int height = ewVar.getHeight() - ewVar.getPaddingBottom();
                    if (i9 <= height - paddingTop) {
                        top = (top + top2) / 2;
                        paddingTop = (paddingTop + height) / 2;
                    }
                    int i10 = top - paddingTop;
                    if (i10 < 0) {
                        ewVar.scrollBy(0, i10);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ((fx7) ((lo4) obj).b).d.g(i5, i4);
                return;
            case 14:
                PushListenerController.lambda$sendRegistrationToServer$0(i5, i4, (String) obj);
                return;
            case 15:
                ((r5b) ((pl2) obj).c).d.g(i5, i4);
                return;
            case 16:
                ((SurfaceTextureHelper) obj).lambda$setTextureSize$2(i5, i4);
                return;
            case 17:
                SurfaceViewRenderer.a((SurfaceViewRenderer) obj, i5, i4);
                return;
            case 18:
                n7c n7cVar = (n7c) obj;
                n7cVar.M = null;
                n7cVar.e = i5;
                n7cVar.f = i4;
                n7cVar.g();
                n7cVar.requestLayout();
                return;
            case 19:
                VoIPGroupNotification.d((Context) obj, i5, i4);
                return;
            default:
                ((VoIPService) obj).lambda$initiateActualEncryptedCall$83(i5, i4);
                return;
        }
    }

    public cv(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public cv(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}
