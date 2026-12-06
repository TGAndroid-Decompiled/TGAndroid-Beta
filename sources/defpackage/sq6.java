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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.ProfileActivity;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;
public final class sq6 implements wa4, bn4, sfb, l27, ov2, d47, a47, NativeLifecycleLock.NativeDisposer, sd9, vj, mn7, ip6, kkc, xr5, t2a, td, wgc, od1, ly4 {
    public final byte a;
    public final Object b;

    public sq6(mga mgaVar) {
        this.a = (byte) 3;
        Bundle bundle = Bundle.EMPTY;
        this.b = mgaVar;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        vb7 vb7Var = (vb7) this.b;
        if (z) {
            long j = i;
            if (vb7Var.s1 != j) {
                vb7Var.s1 = j;
                vb7Var.m1.setText(vb7.A0(j));
            }
            vb7Var.z0(true);
        }
    }

    @Override
    public final qm6 C0() {
        return null;
    }

    @Override
    public final qm6 V0() {
        return null;
    }

    @Override
    public final void a(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override
    public final void accept(Object obj) {
        ((in8) obj).c((im8) this.b);
    }

    @Override
    public final void b(k17 k17Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                Bundle bundle = Bundle.EMPTY;
                k17Var.a(i, (mga) obj);
                return;
            default:
                k17Var.f(i, (tm8) obj);
                return;
        }
    }

    @Override
    public final void c(in8 in8Var, l17 l17Var) {
        ((ov2) this.b).accept(in8Var);
    }

    @Override
    public final boolean d(int i, View view) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                final tb7 tb7Var = (tb7) obj;
                if (i >= tb7Var.J && i < tb7Var.K) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final k97 k97Var = (k97) tb7Var.y.get(i - tb7Var.J);
                    final long B0 = k97.B0(k97Var.k);
                    final boolean D = ai3.D(B0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tb7Var.getResourceProvider(), tb7Var.getParentActivity());
                    if (k97Var.x4()) {
                        if (D) {
                            i2 = 2131747461;
                        } else {
                            i2 = 2131747486;
                        }
                        arrayList.add(fg6.M0(i2, null));
                        if (D) {
                            i3 = 2131232274;
                        } else {
                            i3 = 2131232096;
                        }
                        arrayList3.add(Integer.valueOf(i3));
                    } else {
                        f10.s(null, 2131743144, arrayList, 2131232263, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = ul.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i4 = 0; i4 < size; i4++) {
                        iArr[i4] = ((Integer) arrayList3.get(i4)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                        @Override
                        public final void onClick(DialogInterface dialogInterface, int i5) {
                            e ga;
                            k97 k97Var2 = k97Var;
                            boolean x4 = k97Var2.x4();
                            e eVar = tb7.this;
                            boolean z = D;
                            long j = B0;
                            if (x4) {
                                if (z) {
                                    ga = ProfileActivity.a3(j);
                                } else {
                                    ga = gw1.ga(j);
                                }
                                eVar.presentFragment(ga);
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (z) {
                                bundle.putLong("user_id", j);
                            } else {
                                bundle.putLong("chat_id", -j);
                            }
                            bundle.putInt("message_id", k97Var2.f1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new gw1(bundle));
                            }
                        }
                    };
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.Q = charSequenceArr;
                    wdVar.R = iArr;
                    wdVar.N = onClickListener;
                    tb7Var.showDialog(wdVar);
                }
                return false;
            default:
                pw7 pw7Var = (pw7) obj;
                if (view instanceof ow7) {
                    ow7 ow7Var = (ow7) view;
                    pw7Var.c0(ow7Var.e);
                    ow7Var.performHapticFeedback(0);
                }
                return false;
        }
    }

    @Override
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((MediaSource) obj).lambda$dispose$2(j);
                return;
            default:
                MediaStream.j((MediaStream) obj, j);
                return;
        }
    }

    @Override
    public final void f(float f) {
        sr6 sr6Var = (sr6) this.b;
        wmc wmcVar = sr6Var.f1.b;
        if (wmcVar.f != f) {
            wmcVar.f = f;
            wmcVar.c(false);
        }
        sr6Var.G0(sr6Var.d0);
    }

    @Override
    public final Bitmap g(BitmapFactory.Options options) {
        ct6 ct6Var = (ct6) this.b;
        String str = ct6Var.i;
        if (str == null) {
            str = ct6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final long get() {
        return ((xu4) this.b).z();
    }

    @Override
    public final Object i(Object obj, Object obj2) {
        return e1f.b((List) ((Collection) obj2), new ep6(((zn7) this.b).f, obj));
    }

    @Override
    public final void j() {
        float f;
        oib oibVar = (oib) this.b;
        TextView textView = oibVar.O0;
        boolean a = oibVar.d0.a();
        ImageView imageView = oibVar.N0;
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
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        h08 h08Var;
        h08 h08Var2;
        int i2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 15:
                gib gibVar = (gib) obj3;
                yfc yfcVar = (yfc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                int i3 = yfcVar.d;
                ufb ufbVar = (ufb) yfcVar.H;
                gibVar.d(false, true);
                kjb kjbVar = gibVar.P;
                if (ufbVar != kjbVar.L1 && !kjbVar.Y1) {
                    kjbVar.e1.setSelected(i3);
                    kjbVar.Y1 = true;
                    ej7 ej7Var = new ej7(kjbVar, i3, (byte) 26);
                    oib oibVar = kjbVar.w1;
                    ufb ufbVar2 = kjbVar.L1;
                    if (oibVar != null && ufbVar2 != null) {
                        if (!oibVar.l0()) {
                            ej7Var.run();
                            return;
                        }
                        ufbVar2.f();
                        Utilities.g.b(new fda(kjbVar, oibVar, ufbVar2.i0, ufbVar2.j0, ufbVar2, oibVar.o0.getPainting().E, oibVar.l0(), ej7Var, (byte) 2));
                        return;
                    }
                    ej7Var.run();
                    return;
                }
                return;
            case 23:
                i08 i08Var = (i08) obj3;
                yfc yfcVar2 = (yfc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                float floatValue = ((Float) serializable).floatValue();
                Float f3 = (Float) serializable2;
                int i4 = yfcVar2.d;
                if (i4 == -1) {
                    boolean z = !i08Var.d;
                    i08Var.d = z;
                    ((osb) view2).setChecked(z);
                    i08Var.a.h3.O(true);
                    i08Var.a0(true);
                    return;
                } else if (i4 == -2) {
                    ?? eVar = new e(null);
                    eVar.n = i08Var.n;
                    eVar.c = new j75(i08Var, view2, (byte) 15);
                    i08Var.presentFragment((e) eVar);
                    return;
                } else if (yfcVar2.a == 5 && i4 >= 0 && i4 < i08Var.f.length) {
                    if (!fg6.a0 ? floatValue >= view2.getMeasuredWidth() - ul.M(76.0f) : floatValue <= ul.M(76.0f)) {
                        if (i08Var.f[yfcVar2.d].isEmpty()) {
                            ((jv7) view2).setChecked(true);
                            i08Var.f[yfcVar2.d].add(new h08(0, 1439));
                            i08Var.Z(yfcVar2.d);
                        } else {
                            i08Var.f[yfcVar2.d].clear();
                            ((jv7) view2).setChecked(false);
                        }
                        ((jv7) view2).setValue(i08.d0(i08Var.f[yfcVar2.d]));
                        i08Var.a0(true);
                        return;
                    }
                    int i5 = (yfcVar2.d + 6) % 7;
                    int i6 = 0;
                    for (int i7 = 0; i7 < i08Var.f[i5].size(); i7++) {
                        if (((h08) i08Var.f[i5].get(i7)).b > i6) {
                            i6 = ((h08) i08Var.f[i5].get(i7)).b;
                        }
                    }
                    int max = Math.max(0, i6 - 1439);
                    int i8 = (yfcVar2.d + 1) % 7;
                    int i9 = 1440;
                    for (int i10 = 0; i10 < i08Var.f[i8].size(); i10++) {
                        if (((h08) i08Var.f[i8].get(i10)).a < i9) {
                            i9 = ((h08) i08Var.f[i8].get(i10)).a;
                        }
                    }
                    int i11 = i9 + 1439;
                    CharSequence charSequence = yfcVar2.m;
                    ArrayList arrayList = i08Var.f[yfcVar2.d];
                    int i12 = 0;
                    for (int i13 = 0; i13 < 7; i13++) {
                        ArrayList arrayList2 = i08Var.f[i13];
                        if (arrayList2 != null) {
                            i12 = Math.max(1, arrayList2.size()) + i12;
                        }
                    }
                    k08 k08Var = new k08(charSequence, arrayList, max, i11, 28 - i12);
                    k08Var.f = new ub7(i08Var, (byte) 25);
                    k08Var.h = new sj7(i08Var, yfcVar2, (byte) 26);
                    i08Var.presentFragment(k08Var);
                    return;
                } else {
                    return;
                }
            default:
                final k08 k08Var2 = (k08) obj3;
                yfc yfcVar3 = (yfc) obj;
                final View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                int i14 = k08Var2.c;
                int i15 = k08Var2.d;
                ArrayList arrayList3 = k08Var2.b;
                int i16 = yfcVar3.d;
                if (i16 == -1) {
                    k08Var2.r = !k08Var2.r;
                    arrayList3.clear();
                    if (k08Var2.r) {
                        arrayList3.add(new h08(0, 1439));
                    }
                    osb osbVar = (osb) view3;
                    boolean z2 = k08Var2.r;
                    yfcVar3.e = z2;
                    osbVar.setChecked(z2);
                    boolean z3 = k08Var2.r;
                    if (z3) {
                        i2 = svb.f6;
                    } else {
                        i2 = svb.e6;
                    }
                    osbVar.b(svb.x0(null, i2, false), z3);
                    k08Var2.n.h3.O(true);
                    ub7 ub7Var = k08Var2.f;
                    if (ub7Var != null) {
                        ub7Var.run();
                        return;
                    }
                    return;
                } else if (i16 == -2) {
                    if (!arrayList3.isEmpty() && !k08Var2.Z()) {
                        int i17 = ((h08) f10.g(1, arrayList3)).b;
                        int j = Utilities.j(i17 + 30, i15 - 1, i14);
                        arrayList3.add(new h08(j, Utilities.j((i17 + 1560) / 2, i15, j + 1)));
                    } else {
                        if (k08Var2.Z()) {
                            arrayList3.clear();
                        }
                        int j2 = Utilities.j(480, i15 - 1, i14);
                        arrayList3.add(new h08(j2, Utilities.j(1200, i15, j2 + 1)));
                    }
                    ub7 ub7Var2 = k08Var2.f;
                    if (ub7Var2 != null) {
                        ub7Var2.run();
                    }
                    k08Var2.n.h3.O(true);
                    return;
                } else if (yfcVar3.a == 3 && (i = i16 / 3) >= 0 && i < arrayList3.size()) {
                    int i18 = i - 1;
                    if (i18 >= 0) {
                        h08Var = (h08) arrayList3.get(i18);
                    } else {
                        h08Var = null;
                    }
                    final h08 h08Var3 = (h08) arrayList3.get(i);
                    int i19 = i + 1;
                    if (i19 < arrayList3.size()) {
                        h08Var2 = (h08) arrayList3.get(i19);
                    } else {
                        h08Var2 = null;
                    }
                    int i20 = yfcVar3.d % 3;
                    if (i20 == 0) {
                        Activity parentActivity = k08Var2.getParentActivity();
                        String M0 = fg6.M0(2131752724, null);
                        int i21 = h08Var3.a;
                        if (h08Var != null) {
                            i14 = h08Var.b + 1;
                        }
                        xj.U(parentActivity, M0, i21, i14, h08Var3.b - 1, new mkc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                h08 h08Var4 = h08Var3;
                                View view4 = view3;
                                k08 k08Var3 = k08Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean a0 = k08Var3.a0();
                                        int intValue = num4.intValue();
                                        h08Var4.a = intValue;
                                        ((ksb) view4).w(h08.a(intValue), true);
                                        if (a0 != k08Var3.a0()) {
                                            k08Var3.n.h3.O(true);
                                        }
                                        ub7 ub7Var3 = k08Var3.f;
                                        if (ub7Var3 != null) {
                                            ub7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean a02 = k08Var3.a0();
                                        int intValue2 = num4.intValue();
                                        h08Var4.b = intValue2;
                                        ((ksb) view4).w(h08.a(intValue2), true);
                                        if (a02 != k08Var3.a0()) {
                                            k08Var3.n.h3.O(true);
                                        }
                                        ub7 ub7Var4 = k08Var3.f;
                                        if (ub7Var4 != null) {
                                            ub7Var4.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i20 == 1) {
                        Activity parentActivity2 = k08Var2.getParentActivity();
                        String M02 = fg6.M0(2131752730, null);
                        int i22 = h08Var3.b;
                        int i23 = h08Var3.a + 1;
                        if (h08Var2 != null) {
                            i15 = h08Var2.a - 1;
                        }
                        xj.U(parentActivity2, M02, i22, i23, i15, new mkc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                h08 h08Var4 = h08Var3;
                                View view4 = view3;
                                k08 k08Var3 = k08Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean a0 = k08Var3.a0();
                                        int intValue = num4.intValue();
                                        h08Var4.a = intValue;
                                        ((ksb) view4).w(h08.a(intValue), true);
                                        if (a0 != k08Var3.a0()) {
                                            k08Var3.n.h3.O(true);
                                        }
                                        ub7 ub7Var3 = k08Var3.f;
                                        if (ub7Var3 != null) {
                                            ub7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean a02 = k08Var3.a0();
                                        int intValue2 = num4.intValue();
                                        h08Var4.b = intValue2;
                                        ((ksb) view4).w(h08.a(intValue2), true);
                                        if (a02 != k08Var3.a0()) {
                                            k08Var3.n.h3.O(true);
                                        }
                                        ub7 ub7Var4 = k08Var3.f;
                                        if (ub7Var4 != null) {
                                            ub7Var4.run();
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
                            arrayList3.add(new h08(0, 1439));
                        }
                        k08Var2.n.h3.O(true);
                        ub7 ub7Var3 = k08Var2.f;
                        if (ub7Var3 != null) {
                            ub7Var3.run();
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
    public final Object l(Object obj) {
        em7 em7Var = (em7) obj;
        return Float.valueOf(((ao4) this.b).a / 100.0f);
    }

    @Override
    public final Object m(m27 m27Var, l17 l17Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                a47 a47Var = (a47) obj;
                if (m27Var.i()) {
                    return ms5.b;
                }
                m27Var.t();
                a47Var.c(m27Var.t, l17Var);
                g47.W(m27Var, l17Var, i, new lha(0));
                return ms5.b;
            default:
                return m27Var.o(l17Var, ys5.u((tx6) obj), -1, -9223372036854775807L);
        }
    }

    @Override
    public final void p(int i) {
        hw7 hw7Var = (hw7) this.b;
        if (hw7Var.f == null && !hw7Var.h.e()) {
            hw7Var.n.c.c();
        }
        hw7Var.f();
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        ((vq6) this.b).c0();
    }

    @Override
    public final void r(wd wdVar, int i) {
        zt9 zt9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 20:
                ((jw7) obj).run();
                return;
            case 22:
                pw7 pw7Var = ((mw7) obj).b;
                SparseArray sparseArray = pw7Var.J;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    nw7 nw7Var = (nw7) sparseArray.valueAt(i2);
                    TLRPC.Document document = nw7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        xt9 xt9Var = pw7Var.getMediaDataController().A0;
                        TLRPC.Document document2 = nw7Var.e;
                        ArrayList arrayList2 = xt9Var.e;
                        if (document2 != null) {
                            if (!xt9Var.f) {
                                xt9Var.f(true);
                                xt9Var.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((wt9) arrayList2.get(i3)).a != null && ((wt9) arrayList2.get(i3)).a.id == document2.id) {
                                        arrayList2.remove(i3);
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    if (nw7Var.g != null && (zt9Var = (zt9) pw7Var.getMediaDataController().a0.get(nw7Var.g)) != null) {
                        zt9Var.c = true;
                        zt9Var.a();
                        int i4 = zt9Var.a;
                        df4 H = df4.H(i4);
                        String str = zt9Var.b;
                        H.b(str, false);
                        yw6.d0(i4).k1(str, null, true);
                    }
                    if (nw7Var == pw7Var.H) {
                        pw7Var.N = null;
                        pw7Var.H = (nw7) pw7Var.b.get(0);
                        pw7Var.I = true;
                    }
                    pw7Var.a.remove(nw7Var);
                    pw7Var.c.remove(nw7Var);
                }
                pw7Var.getMediaDataController().A0.h();
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList.get(i5);
                    TL_account.saveRingtone saveringtone = new TL_account.saveRingtone();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    saveringtone.id = tL_inputDocument;
                    tL_inputDocument.id = document3.id;
                    tL_inputDocument.access_hash = document3.access_hash;
                    byte[] bArr = document3.file_reference;
                    tL_inputDocument.file_reference = bArr;
                    if (bArr == null) {
                        tL_inputDocument.file_reference = new byte[0];
                    }
                    saveringtone.unsave = true;
                    pw7Var.getConnectionsManager().sendRequest(saveringtone, new sg2((byte) 0));
                }
                pw7Var.d0();
                pw7Var.i0();
                pw7Var.e.f();
                wdVar.dismiss();
                return;
            case 27:
                ((j38) obj).a.T1.p();
                return;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                fma.r = "";
                fma.w = false;
                fma.x();
                passcodeActivity.getMediaDataController().o();
                int childCount = passcodeActivity.c.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i6);
                        if (childAt instanceof iub) {
                            qwb.X(((iub) childAt).getTextView(), svb.E6, null);
                        } else {
                            i6++;
                        }
                    }
                }
                yt7.e().k(53, new Object[0]);
                passcodeActivity.finishFragment();
                return;
        }
    }

    @Override
    public final boolean s1(int i) {
        return true;
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (z && !TextUtils.isEmpty(musicPlayerService.n)) {
            k97 k97Var = MediaController.z().v0;
            if (k97Var != null) {
                musicPlayerService.a(k97Var, true);
            }
            musicPlayerService.n = null;
        }
    }

    public sq6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void W1(ArrayList arrayList) {
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void D(int i, Drawable drawable) {
    }

    @Override
    public final void J(float f, int i) {
    }
}
