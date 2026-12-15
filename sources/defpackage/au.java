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

    public au(m94 m94Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 8;
        this.d = m94Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run() {
        int i;
        vpc vpcVar;
        byte b = this.a;
        int i2 = 2;
        int i3 = 0;
        int i4 = this.c;
        int i5 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                uw0 uw0Var = (uw0) obj;
                while (i3 < i5 - i4) {
                    uw0Var.goBack();
                    i3++;
                }
                return;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", glc.h(i5).e());
                bundle.putInt("message_id", i4);
                ((e) obj).presentFragment(new gw1(bundle));
                return;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (bm.M(44.0f) * i5) - (i4 / 2)));
                return;
            case 3:
                re2 re2Var = (re2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences = mj7.s1(i4).Z3;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                re2Var.t(i5);
                return;
            case 4:
                ke2 ke2Var = (ke2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences2 = mj7.s1(i4).Z3;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                ke2Var.a(Integer.valueOf(i5));
                return;
            case 5:
                ((ConnectionsManager) obj).lambda$discardConnection$0(i5, i4);
                return;
            case 6:
                jo3 jo3Var = (jo3) obj;
                try {
                    SQLiteCursor queryFinalized = am7.a0(i5).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    uo6 uo6Var = new uo6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (si3.B(longValue)) {
                            if (i4 == 0 || i4 == 3) {
                                int i6 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i6))) {
                                    arrayList3.add(Integer.valueOf(i6));
                                    i = i2;
                                    ?? obj2 = new Object();
                                    obj2.c = longValue;
                                    obj2.b = queryFinalized.intValue(1);
                                    arrayList4.add(obj2);
                                    uo6Var.k(obj2.c, obj2);
                                }
                            }
                            i = i2;
                        } else if (si3.D(longValue)) {
                            if (i4 != i2 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                i = i2;
                                ?? obj22 = new Object();
                                obj22.c = longValue;
                                obj22.b = queryFinalized.intValue(1);
                                arrayList4.add(obj22);
                                uo6Var.k(obj22.c, obj22);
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
                                uo6Var.k(obj222.c, obj222);
                            }
                        }
                        i2 = i;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        am7.a0(i5).V(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                            ko3 ko3Var = (ko3) uo6Var.f(si3.E(((TLRPC.EncryptedChat) arrayList6.get(i7)).id));
                            if (ko3Var != null) {
                                ko3Var.a = (TLObject) arrayList6.get(i7);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        am7.a0(i5).R(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList7.get(i8);
                            long j2 = -chat.id;
                            if (chat.migrated_to != null) {
                                ko3 ko3Var2 = (ko3) uo6Var.f(j2);
                                uo6Var.l(j2);
                                if (ko3Var2 != null) {
                                    arrayList4.remove(ko3Var2);
                                }
                            } else {
                                ko3 ko3Var3 = (ko3) uo6Var.f(j2);
                                if (ko3Var3 != null) {
                                    ko3Var3.a = chat;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        am7.a0(i5).m0(arrayList, arrayList5, false);
                        while (i3 < arrayList5.size()) {
                            TLRPC.User user = (TLRPC.User) arrayList5.get(i3);
                            ko3 ko3Var4 = (ko3) uo6Var.f(user.id);
                            if (ko3Var4 != null) {
                                ko3Var4.a = user;
                            }
                            i3++;
                        }
                    }
                    Collections.sort(arrayList4, new v23((byte) 13));
                    bm.f3(new g33(jo3Var, arrayList4, uo6Var, (byte) 6));
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 7:
                r94 r94Var = (r94) obj;
                r94Var.m.e(24, new vm0(i5, i4, (byte) 2));
                r94Var.m1(2, 14, new jwa(i5, i4));
                return;
            case 8:
                ((m94) obj).a.f1(i5, i4);
                return;
            case 9:
                xg6 xg6Var = (xg6) obj;
                if (xg6Var.d != i5 || xg6Var.e != i4) {
                    xg6Var.d = i5;
                    xg6Var.e = i4;
                    xg6Var.requestLayout();
                    ((rg6) xg6Var.a.b).n = 0L;
                    return;
                }
                return;
            case 10:
                MediaController mediaController = (MediaController) ((qd) obj).c;
                if (i5 == mediaController.l0 && i4 == 4 && (vpcVar = mediaController.k0) != null) {
                    try {
                        vpcVar.l0();
                        mediaController.k0 = null;
                        return;
                    } catch (Exception e2) {
                        cg4.g(e2, true);
                        return;
                    }
                }
                return;
            case 11:
                ((qy6) obj).Z[i5] = i4;
                return;
            case 12:
                xb7 xb7Var = (xb7) ((cv) obj).h3;
                View b2 = xb7Var.b();
                cv cvVar = xb7Var.f;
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
                ((vhb) obj).g(i5 + 1, i4 + 1);
                return;
            case 15:
                ((SurfaceTextureHelper) obj).lambda$setTextureSize$2(i5, i4);
                return;
            case 16:
                SurfaceViewRenderer.a((SurfaceViewRenderer) obj, i5, i4);
                return;
            case 17:
                hxb hxbVar = (hxb) obj;
                hxbVar.J = null;
                hxbVar.e = i5;
                hxbVar.f = i4;
                hxbVar.g();
                hxbVar.requestLayout();
                return;
            case 18:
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
