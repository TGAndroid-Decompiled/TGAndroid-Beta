package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
public final class ug implements te, zt2, wjf, fm7, ujf, zv6, ujb, NativeInstance.PayloadCallback {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public ug(int i, Context context, dpd dpdVar) {
        this.a = (byte) 18;
        this.b = i;
        this.c = context;
        this.d = dpdVar;
    }

    @Override
    public final void accept(java.lang.Object r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ug.accept(java.lang.Object):void");
    }

    @Override
    public final void b(Canvas canvas) {
        ep9 ep9Var = (ep9) this.c;
        AtomicReference atomicReference = ep9Var.H;
        StaticLayout staticLayout = ep9Var.b;
        ArrayList arrayList = ep9Var.x;
        ssa.g((View) this.d, false, this.b, 0, atomicReference, 0, staticLayout, arrayList, canvas, false);
        cta.a(canvas, ep9Var.b);
        pn.drawAnimatedEmojis(canvas, ep9Var.b, ep9Var.I, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f);
    }

    @Override
    public final void c(String str, ArrayList arrayList) {
        o7b o7bVar = (o7b) this.c;
        HashMap hashMap = (HashMap) this.d;
        p7b p7bVar = o7bVar.a;
        int i = p7bVar.T;
        HashMap hashMap2 = p7bVar.M;
        if (this.b == i) {
            int size = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String str2 = ((yv6) arrayList.get(i2)).a;
                ArrayList arrayList2 = (ArrayList) hashMap.get(str2);
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    o7bVar.a();
                    if (!hashMap2.containsKey(arrayList2)) {
                        hashMap2.put(arrayList2, str2);
                        p7bVar.N.add(arrayList2);
                        z = true;
                    }
                }
            }
            if (z) {
                p7bVar.f();
            }
        }
    }

    @Override
    public final void e(Object obj, TLRPC.Document document, Boolean bool) {
        Context context = (Context) this.c;
        dpd dpdVar = (dpd) this.d;
        int i = this.b;
        String str = "😀";
        String W = z77.W(document, "😀", Integer.valueOf(i));
        if (!TextUtils.isEmpty(W)) {
            str = W;
        }
        bf bfVar = new bf(3, null, context);
        ?? tLMethod = new TLMethod();
        tLMethod.stickerset = cw6.c0(dpdVar.set);
        tLMethod.sticker = cw6.d0(document, str);
        ConnectionsManager.getInstance(zhf.w0).sendRequest(tLMethod, new kv0(bfVar, i, document, obj, (Object) tLMethod, (byte) 13));
        try {
            bfVar.r(350L);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        ((rq7) this.c).i1(this.b, (nq7) this.d, (aff) obj, (View) obj2, (Float) serializable, (Float) serializable2);
    }

    @Override
    public final Object l() {
        ((oh2) ((yb0) this.c).d).K((qc0) this.d, this.b + 1, false);
        return null;
    }

    @Override
    public final void q(bf bfVar, int i) {
        int i2;
        byte b = this.a;
        int i3 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                rk rkVar = (rk) obj2;
                ui7 ui7Var = (ui7) obj;
                String trim = rkVar.getText().toString().trim();
                if (trim.length() <= i3 && !trim.isEmpty()) {
                    ui7Var.a(trim);
                    bfVar.dismiss();
                    return;
                }
                pm.E3(rkVar);
                return;
            case 1:
                q51 q51Var = (q51) obj2;
                lnb lnbVar = (lnb) obj;
                String obj3 = q51Var.getText().toString();
                if (obj3.length() > 32) {
                    pm.E3(q51Var);
                    return;
                }
                x51 d = x51.d(i3);
                lnb c = d.c(lnbVar.link);
                if (c != null) {
                    yzb yzbVar = new yzb();
                    yzbVar.message = c.message;
                    yzbVar.entities = c.entities;
                    yzbVar.title = obj3;
                    d.b(c, yzbVar, null);
                }
                bfVar.dismiss();
                return;
            case 2:
                wu1 wu1Var = (wu1) obj2;
                boolean[] zArr = (boolean[]) obj;
                boolean z = zArr[0];
                wu1Var.getMessagesController().Q3(wu1Var.e, wu1Var.f, this.b, false, !zArr[1], z);
                c41 B = j41.B(wu1Var, true, null, null, wu1Var.Na);
                B.j();
                h31 h31Var = B.e;
                h31Var.postDelayed(new r21(h31Var, (byte) 2), 550L);
                return;
            case 3:
                ((wu1) obj2).N9(i3, (z77) obj);
                return;
            case 4:
            case 5:
            case 9:
            case 10:
            case 13:
            case 14:
            default:
                ((StickersActivity) obj2).r0(i3, (ArrayList) obj);
                return;
            case 6:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj;
                rd5 rd5Var = (rd5) ((uc5) obj2).q1.c;
                rd5Var.S2.C(i3, editTextBoldCursor.getText().toString());
                pm.x1(editTextBoldCursor);
                UndoView Y0 = rd5Var.Y0();
                if (i3 == 0) {
                    i2 = 39;
                } else {
                    i2 = 100;
                }
                Y0.j(i2, 0L, null);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().playStartRecordSound();
                    return;
                }
                return;
            case 7:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                HashMap hashMap = (HashMap) obj;
                String str = LaunchActivity.I1;
                ArrayList arrayList = launchActivity.h0;
                if (!arrayList.isEmpty() && pm.L1((e) c50.g(1, arrayList))) {
                    vg6 vg6Var = new vg6(0);
                    vg6Var.P0 = new qi(hashMap, i3, (byte) 10);
                    launchActivity.u0(vg6Var);
                    return;
                }
                return;
            case 8:
                ((vg6) obj2).Q0(900, i3, (s8d) obj);
                return;
            case 11:
                wzf.Y0(i3, (wue) obj, (Context) obj2);
                return;
            case 12:
                ((PasscodeActivity) obj2).y0((vv7) obj, i3);
                return;
            case 15:
                q51 q51Var2 = (q51) obj2;
                qqc qqcVar = (qqc) obj;
                String obj4 = q51Var2.getText().toString();
                if (obj4.length() > 12) {
                    pm.E3(q51Var2);
                    return;
                }
                gg7.w1(i3).B4(p99.e(qqcVar), obj4);
                bfVar.dismiss();
                return;
            case 16:
                ((SessionsActivity) obj2).r0(i3, (boolean[]) obj);
                return;
        }
    }

    @Override
    public final void run(int i, String str) {
        ((VoIPService) this.c).lambda$createGroupInstance$70(this.b, (boolean[]) this.d, i, str);
    }

    public ug(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public ug(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
