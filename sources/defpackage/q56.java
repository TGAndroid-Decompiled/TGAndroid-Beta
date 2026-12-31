package defpackage;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Layout;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;
public final class q56 implements lx7, gb9, te, ka4, jo6, dm4, zab, m17, zt2, f37, c37, NativeLifecycleLock.NativeDisposer, hb9, qk, fm7, wjf, xq5, fr7, rz9 {
    public final byte a;
    public final Object b;

    public q56(zca zcaVar) {
        this.a = (byte) 11;
        Bundle bundle = Bundle.EMPTY;
        this.b = zcaVar;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        ga7 ga7Var = (ga7) this.b;
        if (z) {
            long j = i;
            if (ga7Var.v1 != j) {
                ga7Var.v1 = j;
                ga7Var.p1.setText(ga7.A0(j));
            }
            ga7Var.z0(true);
        }
    }

    @Override
    public final void G0(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                jn6 jn6Var = (jn6) obj;
                jn6Var.setScaleX(pm.V1(1.0f, 1.019f, f));
                jn6Var.setScaleY(pm.V1(1.0f, 1.019f, f));
                return;
            default:
                ((jq6) obj).j0();
                return;
        }
    }

    @Override
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (z && !TextUtils.isEmpty(musicPlayerService.n)) {
            z77 z77Var = MediaController.x().y0;
            if (z77Var != null) {
                musicPlayerService.a(z77Var, true);
            }
            musicPlayerService.n = null;
        }
    }

    @Override
    public final bm6 V() {
        return null;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        r56 r56Var = (r56) this.b;
        ut5 J0 = pm.J0(qbgVar, false);
        if (!r56Var.a.equals(J0)) {
            r56Var.a = J0;
            r56Var.requestLayout();
        }
        int childCount = r56Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            fqf.b(r56Var.getChildAt(i), qbgVar);
        }
        return qbgVar;
    }

    @Override
    public final void accept(Object obj) {
        ((yl8) obj).b((xk8) this.b);
    }

    @Override
    public final void b(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override
    public final void c(k07 k07Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                Bundle bundle = Bundle.EMPTY;
                k07Var.a(i, (zca) obj);
                return;
            default:
                k07Var.h(i, (jl8) obj);
                return;
        }
    }

    @Override
    public final TLRPC.Document d(TLRPC.Document document) {
        qo6 qo6Var = (qo6) this.b;
        qo6Var.b();
        p9c j = qo6Var.j();
        TLRPC.Document[] documentArr = {j.index, j.style, j.glyphs};
        for (int i = 0; i < 3; i++) {
            TLRPC.Document document2 = documentArr[i];
            if (document2.id == document.id) {
                return document2;
            }
        }
        qf6.o("MAP_DOCUMENT_GONE");
        return null;
    }

    @Override
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 17:
                ((MediaSource) obj).lambda$dispose$2(j);
                return;
            default:
                MediaStream.j((MediaStream) obj, j);
                return;
        }
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        int i2;
        int e0;
        boolean[] zArr;
        ac6 ac6Var = (ac6) this.b;
        ArrayList arrayList = ac6Var.s;
        if (view != null && i >= 0 && i < arrayList.size()) {
            ub6 ub6Var = (ub6) arrayList.get(i);
            int i3 = ub6Var.a;
            int i4 = ub6Var.e;
            if (i3 != 3 && i3 != 4) {
                if (i3 == 5 && ub6Var.f) {
                    SharedPreferences g1 = gg7.g1();
                    boolean z = g1.getBoolean("view_animations", true);
                    SharedPreferences.Editor edit = g1.edit();
                    boolean z2 = !z;
                    edit.putBoolean("view_animations", z2);
                    oia.y1 = Boolean.valueOf(z2);
                    edit.commit();
                    ((rre) view).setChecked(z2);
                }
            } else {
                boolean z3 = false;
                if (a3i.f()) {
                    ac6Var.e = j41.b0(ac6Var).M(new wi0(0.1f, ave.v0(null, ave.S5, false)), rf6.M0(2131748505, null)).j();
                    return;
                } else if (ub6Var.a == 3 && Integer.bitCount(i4) > 1 && (!rf6.a0 ? f < view.getMeasuredWidth() - pm.M(75.0f) : f > pm.M(75.0f)) && (e0 = ac6Var.e0(i4)) != -1) {
                    ac6Var.n[e0] = !zArr[e0];
                    ac6Var.k0();
                    ac6Var.j0();
                    return;
                } else {
                    if ((a3i.d(true) & i4) > 0) {
                        z3 = true;
                    }
                    int d = a3i.d(true);
                    if (!z3) {
                        i2 = d | i4;
                    } else {
                        i2 = d & (~i4);
                    }
                    a3i.i = i2;
                    a3i.k();
                    ac6Var.k0();
                }
            }
            j35.f();
        }
    }

    @Override
    public final boolean f(int i, View view) {
        int i2;
        int i3;
        final da7 da7Var = (da7) this.b;
        if (i >= da7Var.M && i < da7Var.N) {
            try {
                view.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
            final z77 z77Var = (z77) da7Var.y.get(i - da7Var.M);
            final long E0 = z77.E0(z77Var.k);
            final boolean D = nth.D(E0);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, da7Var.getResourceProvider(), da7Var.getParentActivity());
            if (z77Var.K4()) {
                if (D) {
                    i2 = 2131747318;
                } else {
                    i2 = 2131747343;
                }
                arrayList.add(rf6.M0(i2, null));
                if (D) {
                    i3 = 2131232281;
                } else {
                    i3 = 2131232103;
                }
                arrayList3.add(Integer.valueOf(i3));
            } else {
                c50.t(null, 2131742959, arrayList, 2131232270, arrayList3);
            }
            arrayList2.add(0);
            CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
            Typeface typeface = pm.a;
            int size = arrayList3.size();
            int[] iArr = new int[size];
            for (int i4 = 0; i4 < size; i4++) {
                iArr[i4] = ((Integer) arrayList3.get(i4)).intValue();
            }
            DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                @Override
                public final void onClick(DialogInterface dialogInterface, int i5) {
                    e ra;
                    z77 z77Var2 = z77Var;
                    boolean K4 = z77Var2.K4();
                    e eVar = da7.this;
                    boolean z = D;
                    long j = E0;
                    if (K4) {
                        if (z) {
                            ra = ProfileActivity.m3(j);
                        } else {
                            ra = wu1.ra(j);
                        }
                        eVar.presentFragment(ra);
                        return;
                    }
                    Bundle bundle = new Bundle();
                    if (z) {
                        bundle.putLong("user_id", j);
                    } else {
                        bundle.putLong("chat_id", -j);
                    }
                    bundle.putInt("message_id", z77Var2.j1());
                    bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                    if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                        eVar.presentFragment(new wu1(bundle));
                    }
                }
            };
            bf bfVar = alertDialog$Builder.a;
            bfVar.T = charSequenceArr;
            bfVar.U = iArr;
            bfVar.Q = onClickListener;
            da7Var.showDialog(bfVar);
        }
        return false;
    }

    @Override
    public final void g(yl8 yl8Var, l07 l07Var) {
        ((zt2) this.b).accept(yl8Var);
    }

    @Override
    public final void h(float f) {
        gr6 gr6Var = (gr6) this.b;
        zmf zmfVar = gr6Var.i1.b;
        if (zmfVar.f != f) {
            zmfVar.f = f;
            zmfVar.c(false);
        }
        gr6Var.G0(gr6Var.g0);
    }

    @Override
    public final Bitmap i(BitmapFactory.Options options) {
        ds6 ds6Var = (ds6) this.b;
        String str = ds6Var.i;
        if (str == null) {
            str = ds6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        kdb kdbVar = (kdb) this.b;
        aff affVar = (aff) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        int i = affVar.d;
        bbb bbbVar = (bbb) affVar.H;
        kdbVar.d(false, true);
        neb nebVar = kdbVar.S;
        if (bbbVar != nebVar.O1 && !nebVar.b2) {
            nebVar.h1.setSelected(i);
            nebVar.b2 = true;
            uh7 uh7Var = new uh7(nebVar, i, (byte) 27);
            sdb sdbVar = nebVar.z1;
            bbb bbbVar2 = nebVar.O1;
            if (sdbVar != null && bbbVar2 != null) {
                if (!sdbVar.l0()) {
                    uh7Var.run();
                    return;
                }
                bbbVar2.f();
                boolean l0 = sdbVar.l0();
                boolean z = sdbVar.s0.getPainting().E;
                Utilities.g.b(new t9a(nebVar, sdbVar, bbbVar2.i0, bbbVar2.j0, bbbVar2, z, l0, uh7Var, (byte) 2));
                return;
            }
            uh7Var.run();
        }
    }

    @Override
    public final boolean k1(int i) {
        return true;
    }

    public final Object l(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                return ((v41) obj3).apply(obj2);
            case 22:
                return ((v41) obj3).apply(obj2);
            default:
                return w2i.b((List) ((Collection) obj2), new sm7((tm7) obj3, obj));
        }
    }

    @Override
    public final Object m(n17 n17Var, l07 l07Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 14:
                c37 c37Var = (c37) obj;
                if (n17Var.i()) {
                    return lr5.b;
                }
                n17Var.t();
                c37Var.g(n17Var.t, l07Var);
                i37.W(n17Var, l07Var, i, new yda(0));
                return lr5.b;
            default:
                return n17Var.o(l07Var, vr5.u((ww6) obj), -1, -9223372036854775807L);
        }
    }

    @Override
    public final boolean n(z77 z77Var, ClickableSpan clickableSpan) {
        return ((mq7) this.b).Z1(z77Var, clickableSpan);
    }

    @Override
    public final bm6 o0() {
        return null;
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ej6 ej6Var = (ej6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", ej6Var.M);
                bundle.putString("ephone", ej6Var.N);
                bundle.putString("phoneFormated", ej6Var.P);
                ?? tLMethod = new TLMethod();
                tLMethod.phone_number = ej6Var.P;
                tLMethod.phone_code_hash = ej6Var.Q;
                ej6Var.d0.getConnectionsManager().sendRequest(tLMethod, new xi6(ej6Var, bundle, tLMethod, (byte) 1), 10);
                return;
            case 3:
                nj6 nj6Var = (nj6) obj;
                nj6Var.H.f2(nj6Var.s, nj6Var.w, nj6Var.x);
                return;
            case 4:
                hk6 hk6Var = (hk6) obj;
                tl6 tl6Var = hk6Var.K;
                tl6Var.R1(0, true);
                ?? tLMethod2 = new TLMethod();
                tLMethod2.reason = "Forgot password";
                ConnectionsManager.getInstance(tl6.Q0(tl6Var)).sendRequest(tLMethod2, new zg5(hk6Var, (byte) 4), 10);
                return;
            default:
                ((hv7) obj).run();
                return;
        }
    }

    @Override
    public final void r(int i) {
        fv7 fv7Var = (fv7) this.b;
        if (fv7Var.f == null && !fv7Var.h.e()) {
            fv7Var.n.c.c();
        }
        fv7Var.f();
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    public q56(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override
    public final void p1(ArrayList arrayList) {
    }

    private final void a(float f, int i) {
    }

    private final void k(float f, int i) {
    }

    @Override
    public final void t0(int i, Drawable drawable) {
    }

    @Override
    public final void o(View view, float f, float f2) {
    }
}
