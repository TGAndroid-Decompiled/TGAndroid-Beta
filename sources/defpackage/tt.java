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
public final class tt implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public tt(s84 s84Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 8;
        this.d = s84Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run() {
        int i;
        inc incVar;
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
                bundle.putLong("user_id", uic.h(i5).e());
                bundle.putInt("message_id", i4);
                ((e) obj).presentFragment(new gw1(bundle));
                return;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (ul.M(44.0f) * i5) - (i4 / 2)));
                return;
            case 3:
                ie2 ie2Var = (ie2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences = qh7.s1(i4).Z3;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                ie2Var.r(i5);
                return;
            case 4:
                be2 be2Var = (be2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences2 = qh7.s1(i4).Z3;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                be2Var.a(Integer.valueOf(i5));
                return;
            case 5:
                ((ConnectionsManager) obj).lambda$discardConnection$0(i5, i4);
                return;
            case 6:
                un3 un3Var = (un3) obj;
                try {
                    SQLiteCursor queryFinalized = gk7.a0(i5).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    qm6 qm6Var = new qm6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (ai3.B(longValue)) {
                            if (i4 == 0 || i4 == 3) {
                                int i6 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i6))) {
                                    arrayList3.add(Integer.valueOf(i6));
                                    i = i2;
                                    ?? obj2 = new Object();
                                    obj2.c = longValue;
                                    obj2.b = queryFinalized.intValue(1);
                                    arrayList4.add(obj2);
                                    qm6Var.k(obj2.c, obj2);
                                }
                            }
                            i = i2;
                        } else if (ai3.D(longValue)) {
                            if (i4 != i2 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                i = i2;
                                ?? obj22 = new Object();
                                obj22.c = longValue;
                                obj22.b = queryFinalized.intValue(1);
                                arrayList4.add(obj22);
                                qm6Var.k(obj22.c, obj22);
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
                                qm6Var.k(obj222.c, obj222);
                            }
                        }
                        i2 = i;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        gk7.a0(i5).V(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                            vn3 vn3Var = (vn3) qm6Var.f(ai3.E(((TLRPC.EncryptedChat) arrayList6.get(i7)).id));
                            if (vn3Var != null) {
                                vn3Var.a = (TLObject) arrayList6.get(i7);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        gk7.a0(i5).R(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList7.get(i8);
                            long j2 = -chat.id;
                            if (chat.migrated_to != null) {
                                vn3 vn3Var2 = (vn3) qm6Var.f(j2);
                                qm6Var.l(j2);
                                if (vn3Var2 != null) {
                                    arrayList4.remove(vn3Var2);
                                }
                            } else {
                                vn3 vn3Var3 = (vn3) qm6Var.f(j2);
                                if (vn3Var3 != null) {
                                    vn3Var3.a = chat;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        gk7.a0(i5).m0(arrayList, arrayList5, false);
                        while (i3 < arrayList5.size()) {
                            TLRPC.User user = (TLRPC.User) arrayList5.get(i3);
                            vn3 vn3Var4 = (vn3) qm6Var.f(user.id);
                            if (vn3Var4 != null) {
                                vn3Var4.a = user;
                            }
                            i3++;
                        }
                    }
                    Collections.sort(arrayList4, new g23((byte) 13));
                    ul.e3(new ix2(un3Var, arrayList4, qm6Var, (byte) 8));
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 7:
                x84 x84Var = (x84) obj;
                x84Var.m.e(24, new pm0(i5, i4, (byte) 2));
                x84Var.m1(2, 14, new gua(i5, i4));
                return;
            case 8:
                ((s84) obj).a.f1(i5, i4);
                return;
            case 9:
                ue6 ue6Var = (ue6) obj;
                if (ue6Var.d != i5 || ue6Var.e != i4) {
                    ue6Var.d = i5;
                    ue6Var.e = i4;
                    ue6Var.requestLayout();
                    ((oe6) ue6Var.a.b).n = 0L;
                    return;
                }
                return;
            case 10:
                MediaController mediaController = (MediaController) ((rd) obj).c;
                if (i5 == mediaController.l0 && i4 == 4 && (incVar = mediaController.k0) != null) {
                    try {
                        incVar.l0();
                        mediaController.k0 = null;
                        return;
                    } catch (Exception e2) {
                        if4.g(e2, true);
                        return;
                    }
                }
                return;
            case 11:
                ((yw6) obj).Z[i5] = i4;
                return;
            case 12:
                ga7 ga7Var = (ga7) ((xu) obj).h3;
                View b2 = ga7Var.b();
                xu xuVar = ga7Var.f;
                if (b2 != null) {
                    int top = b2.getTop() + i5;
                    int top2 = b2.getTop() + i4;
                    int i9 = top2 - top;
                    int paddingTop = xuVar.getPaddingTop();
                    int height = xuVar.getHeight() - xuVar.getPaddingBottom();
                    if (i9 <= height - paddingTop) {
                        top = (top + top2) / 2;
                        paddingTop = (paddingTop + height) / 2;
                    }
                    int i10 = top - paddingTop;
                    if (i10 < 0) {
                        xuVar.scrollBy(0, i10);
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
                tub tubVar = (tub) obj;
                tubVar.J = null;
                tubVar.e = i5;
                tubVar.f = i4;
                tubVar.g();
                tubVar.requestLayout();
                return;
            case 17:
                VoIPGroupNotification.d((Context) obj, i5, i4);
                return;
            default:
                ((VoIPService) obj).lambda$initiateActualEncryptedCall$83(i5, i4);
                return;
        }
    }

    public tt(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public tt(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}
