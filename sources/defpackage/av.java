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
public final class av implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public av(nd4 nd4Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 7;
        this.d = nd4Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run() {
        int i;
        rle rleVar;
        byte b = this.a;
        int i2 = 2;
        int i3 = 0;
        int i4 = this.c;
        int i5 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                cy0 cy0Var = (cy0) obj;
                while (i3 < i5 - i4) {
                    cy0Var.goBack();
                    i3++;
                }
                return;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", mfe.h(i5).e());
                bundle.putInt("message_id", i4);
                ((e) obj).presentFragment(new rx1(bundle));
                return;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (an.M(44.0f) * i5) - (i4 / 2)));
                return;
            case 3:
                og2 og2Var = (og2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences = kq7.w1(i4).c4;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                og2Var.w(i5);
                return;
            case 4:
                ig2 ig2Var = (ig2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences2 = kq7.w1(i4).c4;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                ig2Var.a(Integer.valueOf(i5));
                return;
            case 5:
                wr3 wr3Var = (wr3) obj;
                try {
                    SQLiteCursor queryFinalized = at7.b0(i5).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    fv6 fv6Var = new fv6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (dm3.B(longValue)) {
                            if (i4 == 0 || i4 == 3) {
                                int i6 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i6))) {
                                    arrayList3.add(Integer.valueOf(i6));
                                    i = i2;
                                    ?? obj2 = new Object();
                                    obj2.c = longValue;
                                    obj2.b = queryFinalized.intValue(1);
                                    arrayList4.add(obj2);
                                    fv6Var.k(obj2.c, obj2);
                                }
                            }
                            i = i2;
                        } else if (dm3.D(longValue)) {
                            if (i4 != i2 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                i = i2;
                                ?? obj22 = new Object();
                                obj22.c = longValue;
                                obj22.b = queryFinalized.intValue(1);
                                arrayList4.add(obj22);
                                fv6Var.k(obj22.c, obj22);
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
                                fv6Var.k(obj222.c, obj222);
                            }
                        }
                        i2 = i;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        at7.b0(i5).W(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                            xr3 xr3Var = (xr3) fv6Var.f(dm3.E(((TLRPC.EncryptedChat) arrayList6.get(i7)).id));
                            if (xr3Var != null) {
                                xr3Var.a = (TLObject) arrayList6.get(i7);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        at7.b0(i5).S(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList7.get(i8);
                            long j2 = -chat.id;
                            if (chat.migrated_to != null) {
                                xr3 xr3Var2 = (xr3) fv6Var.f(j2);
                                fv6Var.l(j2);
                                if (xr3Var2 != null) {
                                    arrayList4.remove(xr3Var2);
                                }
                            } else {
                                xr3 xr3Var3 = (xr3) fv6Var.f(j2);
                                if (xr3Var3 != null) {
                                    xr3Var3.a = chat;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        at7.b0(i5).n0(arrayList, arrayList5, false);
                        while (i3 < arrayList5.size()) {
                            TLRPC.User user = (TLRPC.User) arrayList5.get(i3);
                            xr3 xr3Var4 = (xr3) fv6Var.f(user.id);
                            if (xr3Var4 != null) {
                                xr3Var4.a = user;
                            }
                            i3++;
                        }
                    }
                    Collections.sort(arrayList4, new v43((byte) 13));
                    an.h3(new p33(wr3Var, arrayList4, fv6Var, (byte) 7));
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 6:
                td4 td4Var = (td4) obj;
                td4Var.m.e(24, new ho0(i5, i4, (byte) 2));
                td4Var.n1(2, 14, new w5b(i5, i4));
                return;
            case 7:
                ((nd4) obj).a.g1(i5, i4);
                return;
            case 8:
                fn6 fn6Var = (fn6) obj;
                if (fn6Var.d != i5 || fn6Var.e != i4) {
                    fn6Var.d = i5;
                    fn6Var.e = i4;
                    fn6Var.requestLayout();
                    ((zm6) fn6Var.a.b).n = 0L;
                    return;
                }
                return;
            case 9:
                MediaController mediaController = (MediaController) ((re) obj).c;
                if (i5 == mediaController.o0 && i4 == 4 && (rleVar = mediaController.n0) != null) {
                    try {
                        rleVar.l0();
                        mediaController.n0 = null;
                        return;
                    } catch (Exception e2) {
                        mk4.g(e2, true);
                        return;
                    }
                }
                return;
            case 10:
                ((q57) obj).c0[i5] = i4;
                return;
            case 11:
                ri7 ri7Var = (ri7) ((cw) obj).j3;
                View b2 = ri7Var.b();
                cw cwVar = ri7Var.f;
                if (b2 != null) {
                    int top = b2.getTop() + i5;
                    int top2 = b2.getTop() + i4;
                    int i9 = top2 - top;
                    int paddingTop = cwVar.getPaddingTop();
                    int height = cwVar.getHeight() - cwVar.getPaddingBottom();
                    if (i9 <= height - paddingTop) {
                        top = (top + top2) / 2;
                        paddingTop = (paddingTop + height) / 2;
                    }
                    int i10 = top - paddingTop;
                    if (i10 < 0) {
                        cwVar.scrollBy(0, i10);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ((bx7) ((kc5) obj).b).d.i(i5, i4);
                return;
            case 13:
                PushListenerController.lambda$sendRegistrationToServer$0(i5, i4, (String) obj);
                return;
            case 14:
                ((k5b) ((gl2) obj).c).d.i(i5, i4);
                return;
            case 15:
                ((SurfaceTextureHelper) obj).lambda$setTextureSize$2(i5, i4);
                return;
            case 16:
                SurfaceViewRenderer.a((SurfaceViewRenderer) obj, i5, i4);
                return;
            case 17:
                rqd rqdVar = (rqd) obj;
                rqdVar.M = null;
                rqdVar.e = i5;
                rqdVar.f = i4;
                rqdVar.g();
                rqdVar.requestLayout();
                return;
            case 18:
                VoIPGroupNotification.d((Context) obj, i5, i4);
                return;
            default:
                ((VoIPService) obj).lambda$initiateActualEncryptedCall$83(i5, i4);
                return;
        }
    }

    public av(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public av(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}
