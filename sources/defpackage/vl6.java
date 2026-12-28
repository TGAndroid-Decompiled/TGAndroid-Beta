package defpackage;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Layout;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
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
public final class vl6 implements re, kc4, po4, igb, c47, nv2, u57, r57, NativeLifecycleLock.NativeDisposer, af9, ok, gp7, mr6, b8f, du5, u3a, c4f {
    public final byte a;
    public final Object b;

    public vl6(nha nhaVar) {
        this.a = (byte) 7;
        Bundle bundle = Bundle.EMPTY;
        this.b = nhaVar;
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (z && !TextUtils.isEmpty(musicPlayerService.n)) {
            xa7 xa7Var = MediaController.x().y0;
            if (xa7Var != null) {
                musicPlayerService.a(xa7Var, true);
            }
            musicPlayerService.n = null;
        }
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        gd7 gd7Var = (gd7) this.b;
        if (z) {
            long j = i;
            if (gd7Var.v1 != j) {
                gd7Var.v1 = j;
                gd7Var.p1.setText(gd7.B0(j));
            }
            gd7Var.A0(true);
        }
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                fq6 fq6Var = (fq6) obj;
                fq6Var.setScaleX(nm.V1(1.0f, 1.019f, f));
                fq6Var.setScaleY(nm.V1(1.0f, 1.019f, f));
                return;
            default:
                ((zs6) obj).k0();
                return;
        }
    }

    @Override
    public final xo6 L0() {
        return null;
    }

    @Override
    public final void W() {
        float f;
        bjb bjbVar = (bjb) this.b;
        TextView textView = bjbVar.U0;
        boolean a = bjbVar.h0.a();
        ImageView imageView = bjbVar.R0;
        imageView.animate().cancel();
        ViewPropertyAnimator animate = imageView.animate();
        float f2 = 0.6f;
        if (a) {
            f = 1.0f;
        } else {
            f = 0.6f;
        }
        animate.alpha(f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        ViewPropertyAnimator animate2 = textView.animate();
        if (a) {
            f2 = 1.0f;
        }
        animate2.alpha(f2).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override
    public final void a0(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final void accept(Object obj) {
        ((ap8) obj).c((zn8) this.b);
    }

    @Override
    public final void b(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override
    public final void c(b37 b37Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                Bundle bundle = Bundle.EMPTY;
                b37Var.a(i, (nha) obj);
                return;
            default:
                b37Var.f(i, (lo8) obj);
                return;
        }
    }

    @Override
    public final void d(ap8 ap8Var, c37 c37Var) {
        ((nv2) this.b).accept(ap8Var);
    }

    @Override
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 13:
                ((MediaSource) obj).lambda$dispose$2(j);
                return;
            default:
                MediaStream.j((MediaStream) obj, j);
                return;
        }
    }

    @Override
    public final Object e(Object obj, Object obj2) {
        return zqh.b((List) ((Collection) obj2), new ir6(((tp7) this.b).f, obj));
    }

    @Override
    public final boolean f(int i, View view) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                final dd7 dd7Var = (dd7) obj;
                if (i >= dd7Var.M && i < dd7Var.N) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final xa7 xa7Var = (xa7) dd7Var.y.get(i - dd7Var.M);
                    final long E0 = xa7.E0(xa7Var.k);
                    final boolean D = fj3.D(E0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, dd7Var.getResourceProvider(), dd7Var.getParentActivity());
                    if (xa7Var.J4()) {
                        if (D) {
                            i2 = 2131747351;
                        } else {
                            i2 = 2131747376;
                        }
                        arrayList.add(ki6.M0(i2, null));
                        if (D) {
                            i3 = 2131232281;
                        } else {
                            i3 = 2131232103;
                        }
                        arrayList3.add(Integer.valueOf(i3));
                    } else {
                        h50.t(null, 2131742996, arrayList, 2131232270, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = nm.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i4 = 0; i4 < size; i4++) {
                        iArr[i4] = ((Integer) arrayList3.get(i4)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                        @Override
                        public final void onClick(DialogInterface dialogInterface, int i5) {
                            e ra;
                            xa7 xa7Var2 = xa7Var;
                            boolean J4 = xa7Var2.J4();
                            e eVar = dd7.this;
                            boolean z = D;
                            long j = E0;
                            if (J4) {
                                if (z) {
                                    ra = ProfileActivity.m3(j);
                                } else {
                                    ra = yv1.ra(j);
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
                            bundle.putInt("message_id", xa7Var2.j1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new yv1(bundle));
                            }
                        }
                    };
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.T = charSequenceArr;
                    zeVar.U = iArr;
                    zeVar.Q = onClickListener;
                    dd7Var.showDialog(zeVar);
                }
                return false;
            default:
                py7 py7Var = (py7) obj;
                if (view instanceof oy7) {
                    oy7 oy7Var = (oy7) view;
                    py7Var.k0(oy7Var.e);
                    oy7Var.performHapticFeedback(0);
                }
                return false;
        }
    }

    @Override
    public final Bitmap g(BitmapFactory.Options options) {
        uu6 uu6Var = (uu6) this.b;
        String str = uu6Var.i;
        if (str == null) {
            str = uu6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final Object h(d47 d47Var, c37 c37Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                r57 r57Var = (r57) obj;
                if (d47Var.i()) {
                    return su5.b;
                }
                d47Var.t();
                r57Var.d(d47Var.t, c37Var);
                x57.W(d47Var, c37Var, i, new mia(0));
                return su5.b;
            default:
                return d47Var.o(c37Var, dv5.u((nz6) obj), -1, -9223372036854775807L);
        }
    }

    @Override
    public final void i(float f) {
        wt6 wt6Var = (wt6) this.b;
        abf abfVar = wt6Var.i1.b;
        if (abfVar.f != f) {
            abfVar.f = f;
            abfVar.c(false);
        }
        wt6Var.G0(wt6Var.g0);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        p28 p28Var;
        p28 p28Var2;
        int i2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 19:
                tib tibVar = (tib) obj3;
                d3f d3fVar = (d3f) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                int i3 = d3fVar.d;
                kgb kgbVar = (kgb) d3fVar.H;
                tibVar.d(false, true);
                xjb xjbVar = tibVar.S;
                if (kgbVar != xjbVar.O1 && !xjbVar.b2) {
                    xjbVar.h1.setSelected(i3);
                    xjbVar.b2 = true;
                    sk7 sk7Var = new sk7(xjbVar, i3, (byte) 27);
                    bjb bjbVar = xjbVar.z1;
                    kgb kgbVar2 = xjbVar.O1;
                    if (bjbVar != null && kgbVar2 != null) {
                        if (!bjbVar.l0()) {
                            sk7Var.run();
                            return;
                        }
                        kgbVar2.f();
                        Utilities.g.b(new fea(xjbVar, bjbVar, kgbVar2.i0, kgbVar2.j0, kgbVar2, bjbVar.s0.getPainting().E, bjbVar.l0(), sk7Var, (byte) 2));
                        return;
                    }
                    sk7Var.run();
                    return;
                }
                return;
            case 27:
                q28 q28Var = (q28) obj3;
                d3f d3fVar2 = (d3f) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                float floatValue = ((Float) serializable).floatValue();
                Float f3 = (Float) serializable2;
                int i4 = d3fVar2.d;
                if (i4 == -1) {
                    boolean z = !q28Var.d;
                    q28Var.d = z;
                    ((xfe) view2).setChecked(z);
                    q28Var.a.j3.O(true);
                    q28Var.i0(true);
                    return;
                } else if (i4 == -2) {
                    ?? eVar = new e(null);
                    eVar.n = q28Var.n;
                    eVar.c = new aa5(q28Var, view2, (byte) 19);
                    q28Var.presentFragment((e) eVar);
                    return;
                } else if (d3fVar2.a == 5 && i4 >= 0 && i4 < q28Var.f.length) {
                    if (!ki6.a0 ? floatValue >= view2.getMeasuredWidth() - nm.M(76.0f) : floatValue <= nm.M(76.0f)) {
                        if (q28Var.f[d3fVar2.d].isEmpty()) {
                            ((kx7) view2).setChecked(true);
                            q28Var.f[d3fVar2.d].add(new p28(0, 1439));
                            q28Var.h0(d3fVar2.d);
                        } else {
                            q28Var.f[d3fVar2.d].clear();
                            ((kx7) view2).setChecked(false);
                        }
                        ((kx7) view2).setValue(q28.l0(q28Var.f[d3fVar2.d]));
                        q28Var.i0(true);
                        return;
                    }
                    int i5 = (d3fVar2.d + 6) % 7;
                    int i6 = 0;
                    for (int i7 = 0; i7 < q28Var.f[i5].size(); i7++) {
                        if (((p28) q28Var.f[i5].get(i7)).b > i6) {
                            i6 = ((p28) q28Var.f[i5].get(i7)).b;
                        }
                    }
                    int max = Math.max(0, i6 - 1439);
                    int i8 = (d3fVar2.d + 1) % 7;
                    int i9 = 1440;
                    for (int i10 = 0; i10 < q28Var.f[i8].size(); i10++) {
                        if (((p28) q28Var.f[i8].get(i10)).a < i9) {
                            i9 = ((p28) q28Var.f[i8].get(i10)).a;
                        }
                    }
                    int i11 = i9 + 1439;
                    CharSequence charSequence = d3fVar2.m;
                    ArrayList arrayList = q28Var.f[d3fVar2.d];
                    int i12 = 0;
                    for (int i13 = 0; i13 < 7; i13++) {
                        ArrayList arrayList2 = q28Var.f[i13];
                        if (arrayList2 != null) {
                            i12 = Math.max(1, arrayList2.size()) + i12;
                        }
                    }
                    s28 s28Var = new s28(charSequence, arrayList, max, i11, 28 - i12);
                    s28Var.f = new su7(q28Var, (byte) 9);
                    s28Var.h = new wu7(q28Var, d3fVar2, (byte) 12);
                    q28Var.presentFragment(s28Var);
                    return;
                } else {
                    return;
                }
            default:
                final s28 s28Var2 = (s28) obj3;
                d3f d3fVar3 = (d3f) obj;
                final View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                int i14 = s28Var2.c;
                int i15 = s28Var2.d;
                ArrayList arrayList3 = s28Var2.b;
                int i16 = d3fVar3.d;
                if (i16 == -1) {
                    s28Var2.r = !s28Var2.r;
                    arrayList3.clear();
                    if (s28Var2.r) {
                        arrayList3.add(new p28(0, 1439));
                    }
                    xfe xfeVar = (xfe) view3;
                    boolean z2 = s28Var2.r;
                    d3fVar3.e = z2;
                    xfeVar.setChecked(z2);
                    boolean z3 = s28Var2.r;
                    if (z3) {
                        i2 = aje.Z5;
                    } else {
                        i2 = aje.Y5;
                    }
                    xfeVar.b(aje.v0(null, i2, false), z3);
                    s28Var2.n.j3.O(true);
                    su7 su7Var = s28Var2.f;
                    if (su7Var != null) {
                        su7Var.run();
                        return;
                    }
                    return;
                } else if (i16 == -2) {
                    if (!arrayList3.isEmpty() && !s28Var2.h0()) {
                        int i17 = ((p28) h50.g(1, arrayList3)).b;
                        int j = Utilities.j(i17 + 30, i15 - 1, i14);
                        arrayList3.add(new p28(j, Utilities.j((i17 + 1560) / 2, i15, j + 1)));
                    } else {
                        if (s28Var2.h0()) {
                            arrayList3.clear();
                        }
                        int j2 = Utilities.j(480, i15 - 1, i14);
                        arrayList3.add(new p28(j2, Utilities.j(1200, i15, j2 + 1)));
                    }
                    su7 su7Var2 = s28Var2.f;
                    if (su7Var2 != null) {
                        su7Var2.run();
                    }
                    s28Var2.n.j3.O(true);
                    return;
                } else if (d3fVar3.a == 3 && (i = i16 / 3) >= 0 && i < arrayList3.size()) {
                    int i18 = i - 1;
                    if (i18 >= 0) {
                        p28Var = (p28) arrayList3.get(i18);
                    } else {
                        p28Var = null;
                    }
                    final p28 p28Var3 = (p28) arrayList3.get(i);
                    int i19 = i + 1;
                    if (i19 < arrayList3.size()) {
                        p28Var2 = (p28) arrayList3.get(i19);
                    } else {
                        p28Var2 = null;
                    }
                    int i20 = d3fVar3.d % 3;
                    if (i20 == 0) {
                        Activity parentActivity = s28Var2.getParentActivity();
                        String M0 = ki6.M0(2131752693, null);
                        int i21 = p28Var3.a;
                        if (p28Var != null) {
                            i14 = p28Var.b + 1;
                        }
                        qk.U(parentActivity, M0, i21, i14, p28Var3.b - 1, new d8f() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                p28 p28Var4 = p28Var3;
                                View view4 = view3;
                                s28 s28Var3 = s28Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean i0 = s28Var3.i0();
                                        int intValue = num4.intValue();
                                        p28Var4.a = intValue;
                                        ((tfe) view4).w(p28.a(intValue), true);
                                        if (i0 != s28Var3.i0()) {
                                            s28Var3.n.j3.O(true);
                                        }
                                        su7 su7Var3 = s28Var3.f;
                                        if (su7Var3 != null) {
                                            su7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean i02 = s28Var3.i0();
                                        int intValue2 = num4.intValue();
                                        p28Var4.b = intValue2;
                                        ((tfe) view4).w(p28.a(intValue2), true);
                                        if (i02 != s28Var3.i0()) {
                                            s28Var3.n.j3.O(true);
                                        }
                                        su7 su7Var4 = s28Var3.f;
                                        if (su7Var4 != null) {
                                            su7Var4.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i20 == 1) {
                        Activity parentActivity2 = s28Var2.getParentActivity();
                        String M02 = ki6.M0(2131752699, null);
                        int i22 = p28Var3.b;
                        int i23 = p28Var3.a + 1;
                        if (p28Var2 != null) {
                            i15 = p28Var2.a - 1;
                        }
                        qk.U(parentActivity2, M02, i22, i23, i15, new d8f() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                p28 p28Var4 = p28Var3;
                                View view4 = view3;
                                s28 s28Var3 = s28Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean i0 = s28Var3.i0();
                                        int intValue = num4.intValue();
                                        p28Var4.a = intValue;
                                        ((tfe) view4).w(p28.a(intValue), true);
                                        if (i0 != s28Var3.i0()) {
                                            s28Var3.n.j3.O(true);
                                        }
                                        su7 su7Var3 = s28Var3.f;
                                        if (su7Var3 != null) {
                                            su7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean i02 = s28Var3.i0();
                                        int intValue2 = num4.intValue();
                                        p28Var4.b = intValue2;
                                        ((tfe) view4).w(p28.a(intValue2), true);
                                        if (i02 != s28Var3.i0()) {
                                            s28Var3.n.j3.O(true);
                                        }
                                        su7 su7Var4 = s28Var3.f;
                                        if (su7Var4 != null) {
                                            su7Var4.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i20 == 2) {
                        arrayList3.remove(i);
                        if (arrayList3.isEmpty()) {
                            arrayList3.add(new p28(0, 1439));
                        }
                        s28Var2.n.j3.O(true);
                        su7 su7Var3 = s28Var2.f;
                        if (su7Var3 != null) {
                            su7Var3.run();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    @Override
    public final boolean l1(int i) {
        return true;
    }

    @Override
    public final void q(int i) {
        hy7 hy7Var = (hy7) this.b;
        if (hy7Var.f == null && !hy7Var.h.e()) {
            hy7Var.n.c.c();
        }
        hy7Var.f();
    }

    @Override
    public final xo6 r0() {
        return null;
    }

    @Override
    public final void u(ze zeVar, int i) {
        vu9 vu9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bm6 bm6Var = (bm6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", bm6Var.M);
                bundle.putString("ephone", bm6Var.N);
                bundle.putString("phoneFormated", bm6Var.P);
                ?? tLMethod = new TLMethod();
                tLMethod.phone_number = bm6Var.P;
                tLMethod.phone_code_hash = bm6Var.Q;
                bm6Var.d0.getConnectionsManager().sendRequest(tLMethod, new sl6(bm6Var, bundle, tLMethod, (byte) 1), 10);
                return;
            case 1:
                jm6 jm6Var = (jm6) obj;
                jm6Var.H.f2(jm6Var.s, jm6Var.w, jm6Var.x);
                return;
            case 2:
                cn6 cn6Var = (cn6) obj;
                po6 po6Var = cn6Var.K;
                po6Var.R1(0, true);
                ?? tLMethod2 = new TLMethod();
                tLMethod2.reason = "Forgot password";
                ConnectionsManager.getInstance(po6.Q0(po6Var)).sendRequest(tLMethod2, new wj5(cn6Var, (byte) 4), 10);
                return;
            case 24:
                ((jy7) obj).run();
                return;
            default:
                py7 py7Var = ((my7) obj).b;
                SparseArray sparseArray = py7Var.M;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    ny7 ny7Var = (ny7) sparseArray.valueAt(i2);
                    TLRPC.Document document = ny7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        uu9 uu9Var = py7Var.getMediaDataController().D0;
                        TLRPC.Document document2 = ny7Var.e;
                        ArrayList arrayList2 = uu9Var.e;
                        if (document2 != null) {
                            if (!uu9Var.f) {
                                uu9Var.f(true);
                                uu9Var.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((tu9) arrayList2.get(i3)).a != null && ((tu9) arrayList2.get(i3)).a.id == document2.id) {
                                        arrayList2.remove(i3);
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    if (ny7Var.g != null && (vu9Var = (vu9) py7Var.getMediaDataController().d0.get(ny7Var.g)) != null) {
                        vu9Var.c = true;
                        vu9Var.a();
                        int i4 = vu9Var.a;
                        og4 I = og4.I(i4);
                        String str = vu9Var.b;
                        I.b(str, false);
                        sy6.e0(i4).l1(str, null, true);
                    }
                    if (ny7Var == py7Var.K) {
                        py7Var.Q = null;
                        py7Var.K = (ny7) py7Var.b.get(0);
                        py7Var.L = true;
                    }
                    py7Var.a.remove(ny7Var);
                    py7Var.c.remove(ny7Var);
                }
                py7Var.getMediaDataController().D0.h();
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList.get(i5);
                    ?? tLMethod3 = new TLMethod();
                    i3c i3cVar = new i3c((byte) 0);
                    tLMethod3.id = i3cVar;
                    i3cVar.id = document3.id;
                    i3cVar.access_hash = document3.access_hash;
                    byte[] bArr = document3.file_reference;
                    i3cVar.file_reference = bArr;
                    if (bArr == null) {
                        i3cVar.file_reference = new byte[0];
                    }
                    tLMethod3.unsave = true;
                    py7Var.getConnectionsManager().sendRequest(tLMethod3, new ag1((byte) 2));
                }
                py7Var.l0();
                py7Var.q0();
                py7Var.e.f();
                zeVar.dismiss();
                return;
        }
    }

    public vl6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void F1(ArrayList arrayList) {
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
    }

    private final void a(float f, int i) {
    }

    private final void k(float f, int i) {
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }
}
