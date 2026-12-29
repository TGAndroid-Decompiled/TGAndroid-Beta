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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.SurfaceViewRenderer;
public final class mu implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public mu(z94 z94Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 7;
        this.d = z94Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run() {
        int i;
        yff yffVar;
        byte b = this.a;
        int i2 = 2;
        int i3 = 0;
        int i4 = this.c;
        int i5 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                dx0 dx0Var = (dx0) obj;
                while (i3 < i5 - i4) {
                    dx0Var.goBack();
                    i3++;
                }
                return;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", t9f.h(i5).e());
                bundle.putInt("message_id", i4);
                ((e) obj).presentFragment(new yv1(bundle));
                return;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (nm.M(44.0f) * i5) - (i4 / 2)));
                return;
            case 3:
                he2 he2Var = (he2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences = mk7.w1(i4).c4;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                he2Var.z(i5);
                return;
            case 4:
                be2 be2Var = (be2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences2 = mk7.w1(i4).c4;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                be2Var.a(Integer.valueOf(i5));
                return;
            case 5:
                wo3 wo3Var = (wo3) obj;
                try {
                    SQLiteCursor queryFinalized = cn7.c0(i5).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    sp6 sp6Var = new sp6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (gj3.B(longValue)) {
                            if (i4 == 0 || i4 == 3) {
                                int i6 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i6))) {
                                    arrayList3.add(Integer.valueOf(i6));
                                    i = i2;
                                    ?? obj2 = new Object();
                                    obj2.c = longValue;
                                    obj2.b = queryFinalized.intValue(1);
                                    arrayList4.add(obj2);
                                    sp6Var.k(obj2.c, obj2);
                                }
                            }
                            i = i2;
                        } else if (gj3.D(longValue)) {
                            if (i4 != i2 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                i = i2;
                                ?? obj22 = new Object();
                                obj22.c = longValue;
                                obj22.b = queryFinalized.intValue(1);
                                arrayList4.add(obj22);
                                sp6Var.k(obj22.c, obj22);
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
                                sp6Var.k(obj222.c, obj222);
                            }
                        }
                        i2 = i;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        cn7.c0(i5).X(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                            xo3 xo3Var = (xo3) sp6Var.f(gj3.E(((TLRPC.EncryptedChat) arrayList6.get(i7)).id));
                            if (xo3Var != null) {
                                xo3Var.a = (TLObject) arrayList6.get(i7);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        cn7.c0(i5).T(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                            bxb bxbVar = (bxb) arrayList7.get(i8);
                            long j2 = -bxbVar.id;
                            if (bxbVar.migrated_to != null) {
                                xo3 xo3Var2 = (xo3) sp6Var.f(j2);
                                sp6Var.l(j2);
                                if (xo3Var2 != null) {
                                    arrayList4.remove(xo3Var2);
                                }
                            } else {
                                xo3 xo3Var3 = (xo3) sp6Var.f(j2);
                                if (xo3Var3 != null) {
                                    xo3Var3.a = bxbVar;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        cn7.c0(i5).o0(arrayList, arrayList5, false);
                        while (i3 < arrayList5.size()) {
                            k2d k2dVar = (k2d) arrayList5.get(i3);
                            xo3 xo3Var4 = (xo3) sp6Var.f(k2dVar.id);
                            if (xo3Var4 != null) {
                                xo3Var4.a = k2dVar;
                            }
                            i3++;
                        }
                    }
                    Collections.sort(arrayList4, new b23((byte) 13));
                    nm.h3(new ex2(wo3Var, arrayList4, sp6Var, (byte) 8));
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 6:
                fa4 fa4Var = (fa4) obj;
                fa4Var.m.e(24, new ln0(i5, i4, (byte) 2));
                fa4Var.n1(2, 14, new pwa(i5, i4));
                return;
            case 7:
                ((z94) obj).a.g1(i5, i4);
                return;
            case 8:
                dh6 dh6Var = (dh6) obj;
                if (dh6Var.d != i5 || dh6Var.e != i4) {
                    dh6Var.d = i5;
                    dh6Var.e = i4;
                    dh6Var.requestLayout();
                    ((xg6) dh6Var.a.a).n = 0L;
                    return;
                }
                return;
            case 9:
                MediaController mediaController = (MediaController) ((ne) obj).c;
                if (i5 == mediaController.o0 && i4 == 4 && (yffVar = mediaController.n0) != null) {
                    try {
                        yffVar.l0();
                        mediaController.n0 = null;
                        return;
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                        return;
                    }
                }
                return;
            case 10:
                ((zz6) obj).c0[i5] = i4;
                return;
            case 11:
                wc7 wc7Var = (wc7) ((ov) obj).j3;
                View b2 = wc7Var.b();
                ov ovVar = wc7Var.f;
                if (b2 != null) {
                    int top = b2.getTop() + i5;
                    int top2 = b2.getTop() + i4;
                    int i9 = top2 - top;
                    int paddingTop = ovVar.getPaddingTop();
                    int height = ovVar.getHeight() - ovVar.getPaddingBottom();
                    if (i9 <= height - paddingTop) {
                        top = (top + top2) / 2;
                        paddingTop = (paddingTop + height) / 2;
                    }
                    int i10 = top - paddingTop;
                    if (i10 < 0) {
                        ovVar.scrollBy(0, i10);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ((cr7) ((nk4) obj).a).d.f(i5, i4);
                return;
            case 13:
                PushListenerController.lambda$sendRegistrationToServer$0(i5, i4, (String) obj);
                return;
            case 14:
                ((dwa) ((ui2) obj).c).d.f(i5, i4);
                return;
            case 15:
                ((SurfaceTextureHelper) obj).lambda$setTextureSize$2(i5, i4);
                return;
            case 16:
                SurfaceViewRenderer.a((SurfaceViewRenderer) obj, i5, i4);
                return;
            case 17:
                ble bleVar = (ble) obj;
                bleVar.M = null;
                bleVar.e = i5;
                bleVar.f = i4;
                bleVar.g();
                bleVar.requestLayout();
                return;
            case 18:
                VoIPGroupNotification.d((Context) obj, i5, i4);
                return;
            default:
                ((VoIPService) obj).lambda$initiateActualEncryptedCall$83(i5, i4);
                return;
        }
    }

    public mu(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public mu(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}
