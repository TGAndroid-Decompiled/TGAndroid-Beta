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
public final class nu implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public nu(y74 y74Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 7;
        this.d = y74Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run() {
        int i;
        bof bofVar;
        byte b = this.a;
        int i2 = 2;
        int i3 = 0;
        int i4 = this.c;
        int i5 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                sw0 sw0Var = (sw0) obj;
                while (i3 < i5 - i4) {
                    sw0Var.goBack();
                    i3++;
                }
                return;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", zhf.h(i5).e());
                bundle.putInt("message_id", i4);
                ((e) obj).presentFragment(new wu1(bundle));
                return;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (pm.M(44.0f) * i5) - (i4 / 2)));
                return;
            case 3:
                xc2 xc2Var = (xc2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences = gg7.w1(i4).c4;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                xc2Var.Q(i5);
                return;
            case 4:
                rc2 rc2Var = (rc2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences2 = gg7.w1(i4).c4;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                rc2Var.a(Integer.valueOf(i5));
                return;
            case 5:
                gn3 gn3Var = (gn3) obj;
                try {
                    SQLiteCursor queryFinalized = wi7.c0(i5).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    bm6 bm6Var = new bm6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (nth.B(longValue)) {
                            if (i4 == 0 || i4 == 3) {
                                int i6 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i6))) {
                                    arrayList3.add(Integer.valueOf(i6));
                                    i = i2;
                                    ?? obj2 = new Object();
                                    obj2.c = longValue;
                                    obj2.b = queryFinalized.intValue(1);
                                    arrayList4.add(obj2);
                                    bm6Var.k(obj2.c, obj2);
                                }
                            }
                            i = i2;
                        } else if (nth.D(longValue)) {
                            if (i4 != i2 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                i = i2;
                                ?? obj22 = new Object();
                                obj22.c = longValue;
                                obj22.b = queryFinalized.intValue(1);
                                arrayList4.add(obj22);
                                bm6Var.k(obj22.c, obj22);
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
                                bm6Var.k(obj222.c, obj222);
                            }
                        }
                        i2 = i;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        wi7.c0(i5).X(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                            hn3 hn3Var = (hn3) bm6Var.f(nth.E(((TLRPC.EncryptedChat) arrayList6.get(i7)).id));
                            if (hn3Var != null) {
                                hn3Var.a = (TLObject) arrayList6.get(i7);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        wi7.c0(i5).T(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                            iqb iqbVar = (iqb) arrayList7.get(i8);
                            long j2 = -iqbVar.id;
                            if (iqbVar.migrated_to != null) {
                                hn3 hn3Var2 = (hn3) bm6Var.f(j2);
                                bm6Var.l(j2);
                                if (hn3Var2 != null) {
                                    arrayList4.remove(hn3Var2);
                                }
                            } else {
                                hn3 hn3Var3 = (hn3) bm6Var.f(j2);
                                if (hn3Var3 != null) {
                                    hn3Var3.a = iqbVar;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        wi7.c0(i5).o0(arrayList, arrayList5, false);
                        while (i3 < arrayList5.size()) {
                            s8d s8dVar = (s8d) arrayList5.get(i3);
                            hn3 hn3Var4 = (hn3) bm6Var.f(s8dVar.id);
                            if (hn3Var4 != null) {
                                hn3Var4.a = s8dVar;
                            }
                            i3++;
                        }
                    }
                    Collections.sort(arrayList4, new m03((byte) 13));
                    pm.h3(new ov2(gn3Var, arrayList4, bm6Var, (byte) 8));
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 6:
                e84 e84Var = (e84) obj;
                e84Var.m.e(24, new fn0(i5, i4, (byte) 2));
                e84Var.n1(2, 14, new ypa(i5, i4));
                return;
            case 7:
                ((y74) obj).a.g1(i5, i4);
                return;
            case 8:
                pd6 pd6Var = (pd6) obj;
                if (pd6Var.d != i5 || pd6Var.e != i4) {
                    pd6Var.d = i5;
                    pd6Var.e = i4;
                    pd6Var.requestLayout();
                    ((jd6) pd6Var.a.a).n = 0L;
                    return;
                }
                return;
            case 9:
                MediaController mediaController = (MediaController) ((pe) obj).c;
                if (i5 == mediaController.o0 && i4 == 4 && (bofVar = mediaController.n0) != null) {
                    try {
                        bofVar.l0();
                        mediaController.n0 = null;
                        return;
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                        return;
                    }
                }
                return;
            case 10:
                ((cw6) obj).c0[i5] = i4;
                return;
            case 11:
                s87 s87Var = (s87) ((pv) obj).j3;
                View b2 = s87Var.b();
                pv pvVar = s87Var.f;
                if (b2 != null) {
                    int top = b2.getTop() + i5;
                    int top2 = b2.getTop() + i4;
                    int i9 = top2 - top;
                    int paddingTop = pvVar.getPaddingTop();
                    int height = pvVar.getHeight() - pvVar.getPaddingBottom();
                    if (i9 <= height - paddingTop) {
                        top = (top + top2) / 2;
                        paddingTop = (paddingTop + height) / 2;
                    }
                    int i10 = top - paddingTop;
                    if (i10 < 0) {
                        pvVar.scrollBy(0, i10);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ((xm7) ((ej4) obj).b).d.g(i5, i4);
                return;
            case 13:
                PushListenerController.lambda$sendRegistrationToServer$0(i5, i4, (String) obj);
                return;
            case 14:
                ((mpa) ((hh2) obj).c).d.g(i5, i4);
                return;
            case 15:
                ((SurfaceTextureHelper) obj).lambda$setTextureSize$2(i5, i4);
                return;
            case 16:
                SurfaceViewRenderer.a((SurfaceViewRenderer) obj, i5, i4);
                return;
            case 17:
                due dueVar = (due) obj;
                dueVar.M = null;
                dueVar.e = i5;
                dueVar.f = i4;
                dueVar.g();
                dueVar.requestLayout();
                return;
            case 18:
                VoIPGroupNotification.d((Context) obj, i5, i4);
                return;
            default:
                ((VoIPService) obj).lambda$initiateActualEncryptedCall$83(i5, i4);
                return;
        }
    }

    public nu(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public nu(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}
