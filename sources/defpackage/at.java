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
public final class at implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public at(w64 w64Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 8;
        this.d = w64Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run() {
        int i;
        bic bicVar;
        byte b = this.a;
        int i2 = 2;
        int i3 = 0;
        int i4 = this.c;
        int i5 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                nv0 nv0Var = (nv0) obj;
                while (i3 < i5 - i4) {
                    nv0Var.goBack();
                    i3++;
                }
                return;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", pdc.h(i5).e());
                bundle.putInt("message_id", i4);
                ((e) obj).presentFragment(new cv1(bundle));
                return;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (gl.M(44.0f) * i5) - (i4 / 2)));
                return;
            case 3:
                vc2 vc2Var = (vc2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences = ce7.s1(i4).X3;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                vc2Var.p(i5);
                return;
            case 4:
                pc2 pc2Var = (pc2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences2 = ce7.s1(i4).X3;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                pc2Var.a(Integer.valueOf(i5));
                return;
            case 5:
                ((ConnectionsManager) obj).lambda$discardConnection$0(i5, i4);
                return;
            case 6:
                bm3 bm3Var = (bm3) obj;
                try {
                    SQLiteCursor queryFinalized = rg7.a0(i5).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    ej6 ej6Var = new ej6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (fg3.B(longValue)) {
                            if (i4 == 0 || i4 == 3) {
                                int i6 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i6))) {
                                    arrayList3.add(Integer.valueOf(i6));
                                    i = i2;
                                    ?? obj2 = new Object();
                                    obj2.c = longValue;
                                    obj2.b = queryFinalized.intValue(1);
                                    arrayList4.add(obj2);
                                    ej6Var.k(obj2.c, obj2);
                                }
                            }
                            i = i2;
                        } else if (fg3.D(longValue)) {
                            if (i4 != i2 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                i = i2;
                                ?? obj22 = new Object();
                                obj22.c = longValue;
                                obj22.b = queryFinalized.intValue(1);
                                arrayList4.add(obj22);
                                ej6Var.k(obj22.c, obj22);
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
                                ej6Var.k(obj222.c, obj222);
                            }
                        }
                        i2 = i;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        rg7.a0(i5).V(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                            cm3 cm3Var = (cm3) ej6Var.f(fg3.E(((TLRPC.EncryptedChat) arrayList6.get(i7)).id));
                            if (cm3Var != null) {
                                cm3Var.a = (TLObject) arrayList6.get(i7);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        rg7.a0(i5).R(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList7.get(i8);
                            long j2 = -chat.id;
                            if (chat.migrated_to != null) {
                                cm3 cm3Var2 = (cm3) ej6Var.f(j2);
                                ej6Var.l(j2);
                                if (cm3Var2 != null) {
                                    arrayList4.remove(cm3Var2);
                                }
                            } else {
                                cm3 cm3Var3 = (cm3) ej6Var.f(j2);
                                if (cm3Var3 != null) {
                                    cm3Var3.a = chat;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        rg7.a0(i5).m0(arrayList, arrayList5, false);
                        while (i3 < arrayList5.size()) {
                            TLRPC.User user = (TLRPC.User) arrayList5.get(i3);
                            cm3 cm3Var4 = (cm3) ej6Var.f(user.id);
                            if (cm3Var4 != null) {
                                cm3Var4.a = user;
                            }
                            i3++;
                        }
                    }
                    Collections.sort(arrayList4, new o03((byte) 13));
                    gl.d3(new lv2(bm3Var, arrayList4, ej6Var, (byte) 9));
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 7:
                b74 b74Var = (b74) obj;
                b74Var.m.e(24, new ml0(i5, i4, (byte) 2));
                b74Var.m1(2, 14, new dpa(i5, i4));
                return;
            case 8:
                ((w64) obj).a.f1(i5, i4);
                return;
            case 9:
                ib6 ib6Var = (ib6) obj;
                if (ib6Var.d != i5 || ib6Var.e != i4) {
                    ib6Var.d = i5;
                    ib6Var.e = i4;
                    ib6Var.requestLayout();
                    ((bb6) ib6Var.a.b).n = 0L;
                    return;
                }
                return;
            case 10:
                MediaController mediaController = (MediaController) ((dd) obj).c;
                if (i5 == mediaController.l0 && i4 == 4 && (bicVar = mediaController.k0) != null) {
                    try {
                        bicVar.l0();
                        mediaController.k0 = null;
                        return;
                    } catch (Exception e2) {
                        yc4.g(e2, true);
                        return;
                    }
                }
                return;
            case 11:
                ((ot6) obj).Z[i5] = i4;
                return;
            case 12:
                t67 t67Var = (t67) ((fu) obj).g3;
                View b2 = t67Var.b();
                fu fuVar = t67Var.f;
                if (b2 != null) {
                    int top = b2.getTop() + i5;
                    int top2 = b2.getTop() + i4;
                    int i9 = top2 - top;
                    int paddingTop = fuVar.getPaddingTop();
                    int height = fuVar.getHeight() - fuVar.getPaddingBottom();
                    if (i9 <= height - paddingTop) {
                        top = (top + top2) / 2;
                        paddingTop = (paddingTop + height) / 2;
                    }
                    int i10 = top - paddingTop;
                    if (i10 < 0) {
                        fuVar.scrollBy(0, i10);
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
                rpb rpbVar = (rpb) obj;
                rpbVar.J = null;
                rpbVar.e = i5;
                rpbVar.f = i4;
                rpbVar.g();
                rpbVar.requestLayout();
                return;
            case 17:
                VoIPGroupNotification.d((Context) obj, i5, i4);
                return;
            default:
                ((VoIPService) obj).lambda$initiateActualEncryptedCall$83(i5, i4);
                return;
        }
    }

    public at(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public at(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}
