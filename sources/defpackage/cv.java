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

    public cv(sd4 sd4Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 8;
        this.d = sd4Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run() {
        int i;
        a1d a1dVar;
        byte b = this.a;
        int i2 = 2;
        int i3 = 0;
        int i4 = this.c;
        int i5 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                gy0 gy0Var = (gy0) obj;
                while (i3 < i5 - i4) {
                    gy0Var.goBack();
                    i3++;
                }
                return;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", yuc.h(i5).e());
                bundle.putInt("message_id", i4);
                ((e) obj).presentFragment(new wx1(bundle));
                return;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (cn.M(44.0f) * i5) - (i4 / 2)));
                return;
            case 3:
                vg2 vg2Var = (vg2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences = cq7.w1(i4).c4;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                vg2Var.x(i5);
                return;
            case 4:
                pg2 pg2Var = (pg2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences2 = cq7.w1(i4).c4;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                pg2Var.a(Integer.valueOf(i5));
                return;
            case 5:
                ((ConnectionsManager) obj).lambda$discardConnection$0(i5, i4);
                return;
            case 6:
                as3 as3Var = (as3) obj;
                try {
                    SQLiteCursor queryFinalized = qs7.a0(i5).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    jv6 jv6Var = new jv6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (im3.B(longValue)) {
                            if (i4 == 0 || i4 == 3) {
                                int i6 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i6))) {
                                    arrayList3.add(Integer.valueOf(i6));
                                    i = i2;
                                    ?? obj2 = new Object();
                                    obj2.c = longValue;
                                    obj2.b = queryFinalized.intValue(1);
                                    arrayList4.add(obj2);
                                    jv6Var.k(obj2.c, obj2);
                                }
                            }
                            i = i2;
                        } else if (im3.D(longValue)) {
                            if (i4 != i2 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                i = i2;
                                ?? obj22 = new Object();
                                obj22.c = longValue;
                                obj22.b = queryFinalized.intValue(1);
                                arrayList4.add(obj22);
                                jv6Var.k(obj22.c, obj22);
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
                                jv6Var.k(obj222.c, obj222);
                            }
                        }
                        i2 = i;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        qs7.a0(i5).V(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                            bs3 bs3Var = (bs3) jv6Var.f(im3.E(((TLRPC.EncryptedChat) arrayList6.get(i7)).id));
                            if (bs3Var != null) {
                                bs3Var.a = (TLObject) arrayList6.get(i7);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        qs7.a0(i5).R(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList7.get(i8);
                            long j2 = -chat.id;
                            if (chat.migrated_to != null) {
                                bs3 bs3Var2 = (bs3) jv6Var.f(j2);
                                jv6Var.l(j2);
                                if (bs3Var2 != null) {
                                    arrayList4.remove(bs3Var2);
                                }
                            } else {
                                bs3 bs3Var3 = (bs3) jv6Var.f(j2);
                                if (bs3Var3 != null) {
                                    bs3Var3.a = chat;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        qs7.a0(i5).m0(arrayList, arrayList5, false);
                        while (i3 < arrayList5.size()) {
                            TLRPC.User user = (TLRPC.User) arrayList5.get(i3);
                            bs3 bs3Var4 = (bs3) jv6Var.f(user.id);
                            if (bs3Var4 != null) {
                                bs3Var4.a = user;
                            }
                            i3++;
                        }
                    }
                    Collections.sort(arrayList4, new b53((byte) 13));
                    cn.g3(new v33(as3Var, arrayList4, jv6Var, (byte) 7));
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 7:
                yd4 yd4Var = (yd4) obj;
                yd4Var.m.e(24, new ko0(i5, i4, (byte) 2));
                yd4Var.n1(2, 14, new e5b(i5, i4));
                return;
            case 8:
                ((sd4) obj).a.g1(i5, i4);
                return;
            case 9:
                jn6 jn6Var = (jn6) obj;
                if (jn6Var.d != i5 || jn6Var.e != i4) {
                    jn6Var.d = i5;
                    jn6Var.e = i4;
                    jn6Var.requestLayout();
                    ((dn6) jn6Var.a.b).n = 0L;
                    return;
                }
                return;
            case 10:
                MediaController mediaController = (MediaController) ((re) obj).c;
                if (i5 == mediaController.o0 && i4 == 4 && (a1dVar = mediaController.n0) != null) {
                    try {
                        a1dVar.l0();
                        mediaController.n0 = null;
                        return;
                    } catch (Exception e2) {
                        rk4.g(e2, true);
                        return;
                    }
                }
                return;
            case 11:
                ((i57) obj).c0[i5] = i4;
                return;
            case 12:
                mi7 mi7Var = (mi7) ((ew) obj).j3;
                View b2 = mi7Var.b();
                ew ewVar = mi7Var.f;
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
                ((rw7) ((jo4) obj).b).d.g(i5, i4);
                return;
            case 14:
                PushListenerController.lambda$sendRegistrationToServer$0(i5, i4, (String) obj);
                return;
            case 15:
                ((s4b) ((nl2) obj).c).d.g(i5, i4);
                return;
            case 16:
                ((SurfaceTextureHelper) obj).lambda$setTextureSize$2(i5, i4);
                return;
            case 17:
                SurfaceViewRenderer.a((SurfaceViewRenderer) obj, i5, i4);
                return;
            case 18:
                g6c g6cVar = (g6c) obj;
                g6cVar.M = null;
                g6cVar.e = i5;
                g6cVar.f = i4;
                g6cVar.g();
                g6cVar.requestLayout();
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
