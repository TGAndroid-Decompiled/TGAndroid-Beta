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
public final class au implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public au(j94 j94Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 8;
        this.d = j94Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run() {
        int i;
        ctc ctcVar;
        byte b = this.a;
        int i2 = 2;
        int i3 = 0;
        int i4 = this.c;
        int i5 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                qw0 qw0Var = (qw0) obj;
                while (i3 < i5 - i4) {
                    qw0Var.goBack();
                    i3++;
                }
                return;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", znc.h(i5).e());
                bundle.putInt("message_id", i4);
                ((e) obj).presentFragment(new zv1(bundle));
                return;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (bm.M(44.0f) * i5) - (i4 / 2)));
                return;
            case 3:
                re2 re2Var = (re2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences = pk7.u1(i4).Z3;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                re2Var.t(i5);
                return;
            case 4:
                ke2 ke2Var = (ke2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences2 = pk7.u1(i4).Z3;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                ke2Var.a(Integer.valueOf(i5));
                return;
            case 5:
                ((ConnectionsManager) obj).lambda$discardConnection$0(i5, i4);
                return;
            case 6:
                ko3 ko3Var = (ko3) obj;
                try {
                    SQLiteCursor queryFinalized = en7.a0(i5).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    kp6 kp6Var = new kp6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (qi3.B(longValue)) {
                            if (i4 == 0 || i4 == 3) {
                                int i6 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i6))) {
                                    arrayList3.add(Integer.valueOf(i6));
                                    i = i2;
                                    ?? obj2 = new Object();
                                    obj2.c = longValue;
                                    obj2.b = queryFinalized.intValue(1);
                                    arrayList4.add(obj2);
                                    kp6Var.k(obj2.c, obj2);
                                }
                            }
                            i = i2;
                        } else if (qi3.D(longValue)) {
                            if (i4 != i2 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                i = i2;
                                ?? obj22 = new Object();
                                obj22.c = longValue;
                                obj22.b = queryFinalized.intValue(1);
                                arrayList4.add(obj22);
                                kp6Var.k(obj22.c, obj22);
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
                                kp6Var.k(obj222.c, obj222);
                            }
                        }
                        i2 = i;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        en7.a0(i5).V(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                            lo3 lo3Var = (lo3) kp6Var.f(qi3.E(((TLRPC.EncryptedChat) arrayList6.get(i7)).id));
                            if (lo3Var != null) {
                                lo3Var.a = (TLObject) arrayList6.get(i7);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        en7.a0(i5).R(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList7.get(i8);
                            long j2 = -chat.id;
                            if (chat.migrated_to != null) {
                                lo3 lo3Var2 = (lo3) kp6Var.f(j2);
                                kp6Var.l(j2);
                                if (lo3Var2 != null) {
                                    arrayList4.remove(lo3Var2);
                                }
                            } else {
                                lo3 lo3Var3 = (lo3) kp6Var.f(j2);
                                if (lo3Var3 != null) {
                                    lo3Var3.a = chat;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        en7.a0(i5).m0(arrayList, arrayList5, false);
                        while (i3 < arrayList5.size()) {
                            TLRPC.User user = (TLRPC.User) arrayList5.get(i3);
                            lo3 lo3Var4 = (lo3) kp6Var.f(user.id);
                            if (lo3Var4 != null) {
                                lo3Var4.a = user;
                            }
                            i3++;
                        }
                    }
                    Collections.sort(arrayList4, new t23((byte) 13));
                    bm.g3(new n13(ko3Var, arrayList4, kp6Var, (byte) 7));
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 7:
                o94 o94Var = (o94) obj;
                o94Var.m.e(24, new tm0(i5, i4, (byte) 2));
                o94Var.m1(2, 14, new kya(i5, i4));
                return;
            case 8:
                ((j94) obj).a.f1(i5, i4);
                return;
            case 9:
                lh6 lh6Var = (lh6) obj;
                if (lh6Var.d != i5 || lh6Var.e != i4) {
                    lh6Var.d = i5;
                    lh6Var.e = i4;
                    lh6Var.requestLayout();
                    ((fh6) lh6Var.a.b).n = 0L;
                    return;
                }
                return;
            case 10:
                MediaController mediaController = (MediaController) ((qd) obj).c;
                if (i5 == mediaController.l0 && i4 == 4 && (ctcVar = mediaController.k0) != null) {
                    try {
                        ctcVar.l0();
                        mediaController.k0 = null;
                        return;
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                        return;
                    }
                }
                return;
            case 11:
                ((uz6) obj).Z[i5] = i4;
                return;
            case 12:
                bd7 bd7Var = (bd7) ((cv) obj).g3;
                View b2 = bd7Var.b();
                cv cvVar = bd7Var.f;
                if (b2 != null) {
                    int top = b2.getTop() + i5;
                    int top2 = b2.getTop() + i4;
                    int i9 = top2 - top;
                    int paddingTop = cvVar.getPaddingTop();
                    int height = cvVar.getHeight() - cvVar.getPaddingBottom();
                    if (i9 <= height - paddingTop) {
                        top = (top + top2) / 2;
                        paddingTop = (paddingTop + height) / 2;
                    }
                    int i10 = top - paddingTop;
                    if (i10 < 0) {
                        cvVar.scrollBy(0, i10);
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
                qzb qzbVar = (qzb) obj;
                qzbVar.J = null;
                qzbVar.e = i5;
                qzbVar.f = i4;
                qzbVar.g();
                qzbVar.requestLayout();
                return;
            case 17:
                VoIPGroupNotification.d((Context) obj, i5, i4);
                return;
            default:
                ((VoIPService) obj).lambda$initiateActualEncryptedCall$83(i5, i4);
                return;
        }
    }

    public au(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public au(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}
