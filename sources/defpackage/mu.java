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

    public mu(y94 y94Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 7;
        this.d = y94Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run() {
        int i;
        ccf ccfVar;
        byte b = this.a;
        int i2 = 2;
        int i3 = 0;
        int i4 = this.c;
        int i5 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                cx0 cx0Var = (cx0) obj;
                while (i3 < i5 - i4) {
                    cx0Var.goBack();
                    i3++;
                }
                return;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", b6f.h(i5).e());
                bundle.putInt("message_id", i4);
                ((e) obj).presentFragment(new yv1(bundle));
                return;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (nm.M(44.0f) * i5) - (i4 / 2)));
                return;
            case 3:
                ge2 ge2Var = (ge2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences = gj7.w1(i4).c4;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                ge2Var.z(i5);
                return;
            case 4:
                ae2 ae2Var = (ae2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences2 = gj7.w1(i4).c4;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                ae2Var.a(Integer.valueOf(i5));
                return;
            case 5:
                vo3 vo3Var = (vo3) obj;
                try {
                    SQLiteCursor queryFinalized = xl7.b0(i5).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    xo6 xo6Var = new xo6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (fj3.B(longValue)) {
                            if (i4 == 0 || i4 == 3) {
                                int i6 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i6))) {
                                    arrayList3.add(Integer.valueOf(i6));
                                    i = i2;
                                    ?? obj2 = new Object();
                                    obj2.c = longValue;
                                    obj2.b = queryFinalized.intValue(1);
                                    arrayList4.add(obj2);
                                    xo6Var.k(obj2.c, obj2);
                                }
                            }
                            i = i2;
                        } else if (fj3.D(longValue)) {
                            if (i4 != i2 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                i = i2;
                                ?? obj22 = new Object();
                                obj22.c = longValue;
                                obj22.b = queryFinalized.intValue(1);
                                arrayList4.add(obj22);
                                xo6Var.k(obj22.c, obj22);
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
                                xo6Var.k(obj222.c, obj222);
                            }
                        }
                        i2 = i;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        xl7.b0(i5).W(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                            wo3 wo3Var = (wo3) xo6Var.f(fj3.E(((TLRPC.EncryptedChat) arrayList6.get(i7)).id));
                            if (wo3Var != null) {
                                wo3Var.a = (TLObject) arrayList6.get(i7);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        xl7.b0(i5).S(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                            tub tubVar = (tub) arrayList7.get(i8);
                            long j2 = -tubVar.id;
                            if (tubVar.migrated_to != null) {
                                wo3 wo3Var2 = (wo3) xo6Var.f(j2);
                                xo6Var.l(j2);
                                if (wo3Var2 != null) {
                                    arrayList4.remove(wo3Var2);
                                }
                            } else {
                                wo3 wo3Var3 = (wo3) xo6Var.f(j2);
                                if (wo3Var3 != null) {
                                    wo3Var3.a = tubVar;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        xl7.b0(i5).n0(arrayList, arrayList5, false);
                        while (i3 < arrayList5.size()) {
                            qzc qzcVar = (qzc) arrayList5.get(i3);
                            wo3 wo3Var4 = (wo3) xo6Var.f(qzcVar.id);
                            if (wo3Var4 != null) {
                                wo3Var4.a = qzcVar;
                            }
                            i3++;
                        }
                    }
                    Collections.sort(arrayList4, new a23((byte) 13));
                    nm.h3(new u03(vo3Var, arrayList4, xo6Var, (byte) 7));
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 6:
                ea4 ea4Var = (ea4) obj;
                ea4Var.m.e(24, new ln0(i5, i4, (byte) 2));
                ea4Var.n1(2, 14, new vua(i5, i4));
                return;
            case 7:
                ((y94) obj).a.g1(i5, i4);
                return;
            case 8:
                zg6 zg6Var = (zg6) obj;
                if (zg6Var.d != i5 || zg6Var.e != i4) {
                    zg6Var.d = i5;
                    zg6Var.e = i4;
                    zg6Var.requestLayout();
                    ((tg6) zg6Var.a.a).n = 0L;
                    return;
                }
                return;
            case 9:
                MediaController mediaController = (MediaController) ((ne) obj).c;
                if (i5 == mediaController.o0 && i4 == 4 && (ccfVar = mediaController.n0) != null) {
                    try {
                        ccfVar.l0();
                        mediaController.n0 = null;
                        return;
                    } catch (Exception e2) {
                        tg4.g(e2, true);
                        return;
                    }
                }
                return;
            case 10:
                ((sy6) obj).c0[i5] = i4;
                return;
            case 11:
                qb7 qb7Var = (qb7) ((ov) obj).j3;
                View b2 = qb7Var.b();
                ov ovVar = qb7Var.f;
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
                ((xp7) ((mk4) obj).a).d.f(i5, i4);
                return;
            case 13:
                PushListenerController.lambda$sendRegistrationToServer$0(i5, i4, (String) obj);
                return;
            case 14:
                ((jua) ((ti2) obj).c).d.f(i5, i4);
                return;
            case 15:
                ((SurfaceTextureHelper) obj).lambda$setTextureSize$2(i5, i4);
                return;
            case 16:
                SurfaceViewRenderer.a((SurfaceViewRenderer) obj, i5, i4);
                return;
            case 17:
                die dieVar = (die) obj;
                dieVar.M = null;
                dieVar.e = i5;
                dieVar.f = i4;
                dieVar.g();
                dieVar.requestLayout();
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
