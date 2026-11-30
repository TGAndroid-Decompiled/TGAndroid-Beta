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
public final class gn6 implements b94, tk4, pab, bz6, xt2, t07, q07, NativeLifecycleLock.NativeDisposer, b99, gj, dk7, wl6, efc, no5, it7, by9, ed, rbc, kc1 {
    public final byte a;
    public final Object b;

    public gn6(uba ubaVar) {
        this.a = (byte) 3;
        Bundle bundle = Bundle.EMPTY;
        this.b = ubaVar;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final ej6 D0() {
        return null;
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        zn7 zn7Var = (zn7) this.b;
        lr5 I0 = gl.I0(i5dVar, false);
        zn7Var.G = I0.d;
        zn7Var.P = i5dVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        zn7Var.Q0(false);
        view.post(new hn7(zn7Var, (byte) 1));
        return i5d.b;
    }

    @Override
    public final ej6 Z0() {
        return null;
    }

    @Override
    public final void a(ay6 ay6Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                Bundle bundle = Bundle.EMPTY;
                ay6Var.a(i, (uba) obj);
                return;
            default:
                ay6Var.f(i, (bi8) obj);
                return;
        }
    }

    @Override
    public final void accept(Object obj) {
        ((qi8) obj).c((qh8) this.b);
    }

    @Override
    public final void b(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override
    public final Object c(Object obj, Object obj2) {
        return lve.b((List) ((Collection) obj2), new sl6(((qk7) this.b).f, obj));
    }

    @Override
    public final void d(qi8 qi8Var, by6 by6Var) {
        ((xt2) this.b).accept(qi8Var);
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
    public final boolean e(int i, View view) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                final g87 g87Var = (g87) obj;
                if (i >= g87Var.J && i < g87Var.K) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final y57 y57Var = (y57) g87Var.y.get(i - g87Var.J);
                    final long B0 = y57.B0(y57Var.k);
                    final boolean D = fg3.D(B0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, g87Var.getResourceProvider(), g87Var.getParentActivity());
                    if (y57Var.w4()) {
                        if (D) {
                            i2 = 2131747505;
                        } else {
                            i2 = 2131747530;
                        }
                        arrayList.add(sc6.M0(i2, null));
                        if (D) {
                            i3 = 2131232274;
                        } else {
                            i3 = 2131232096;
                        }
                        arrayList3.add(Integer.valueOf(i3));
                    } else {
                        b00.s(null, 2131743194, arrayList, 2131232263, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = gl.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i4 = 0; i4 < size; i4++) {
                        iArr[i4] = ((Integer) arrayList3.get(i4)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                        @Override
                        public final void onClick(DialogInterface dialogInterface, int i5) {
                            e ga;
                            y57 y57Var2 = y57Var;
                            boolean w4 = y57Var2.w4();
                            e eVar = g87.this;
                            boolean z = D;
                            long j = B0;
                            if (w4) {
                                if (z) {
                                    ga = ProfileActivity.P2(j);
                                } else {
                                    ga = cv1.ga(j);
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
                            bundle.putInt("message_id", y57Var2.e1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new cv1(bundle));
                            }
                        }
                    };
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.Q = charSequenceArr;
                    hdVar.R = iArr;
                    hdVar.N = onClickListener;
                    g87Var.showDialog(hdVar);
                }
                return false;
            default:
                vr7 vr7Var = (vr7) obj;
                if (view instanceof ur7) {
                    ur7 ur7Var = (ur7) view;
                    vr7Var.a0(ur7Var.e);
                    ur7Var.performHapticFeedback(0);
                }
                return false;
        }
    }

    @Override
    public final void f() {
        float f;
        ndb ndbVar = (ndb) this.b;
        TextView textView = ndbVar.Y0;
        boolean a = ndbVar.n0.a();
        ImageView imageView = ndbVar.X0;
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
    public final Bitmap g(BitmapFactory.Options options) {
        rp6 rp6Var = (rp6) this.b;
        String str = rp6Var.i;
        if (str == null) {
            str = rp6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final long get() {
        return ((hk4) this.b).z();
    }

    @Override
    public final void h(float f) {
        go6 go6Var = (go6) this.b;
        qhc qhcVar = go6Var.f1.b;
        if (qhcVar.f != f) {
            qhcVar.f = f;
            qhcVar.c(false);
        }
        go6Var.G0(go6Var.d0);
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        qv7 qv7Var;
        qv7 qv7Var2;
        int i2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 15:
                fdb fdbVar = (fdb) obj3;
                tac tacVar = (tac) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                int i3 = tacVar.d;
                rab rabVar = (rab) tacVar.H;
                fdbVar.d(false, true);
                jeb jebVar = fdbVar.P;
                if (rabVar != jebVar.L1 && !jebVar.Y1) {
                    jebVar.e1.setSelected(i3);
                    jebVar.Y1 = true;
                    vf7 vf7Var = new vf7(jebVar, i3, (byte) 22);
                    ndb ndbVar = jebVar.w1;
                    rab rabVar2 = jebVar.L1;
                    if (ndbVar != null && rabVar2 != null) {
                        if (!ndbVar.r0()) {
                            vf7Var.run();
                            return;
                        }
                        rabVar2.f();
                        Utilities.g.c(new m8a(jebVar, ndbVar, rabVar2.i0, rabVar2.j0, rabVar2, ndbVar.y0.getPainting().E, ndbVar.r0(), vf7Var, (byte) 2));
                        return;
                    }
                    vf7Var.run();
                    return;
                }
                return;
            case 24:
                rv7 rv7Var = (rv7) obj3;
                tac tacVar2 = (tac) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                float floatValue = ((Float) serializable).floatValue();
                Float f3 = (Float) serializable2;
                int i4 = tacVar2.d;
                if (i4 == -1) {
                    boolean z = !rv7Var.d;
                    rv7Var.d = z;
                    ((lnb) view2).setChecked(z);
                    rv7Var.a.g3.O(true);
                    rv7Var.Y(true);
                    return;
                } else if (i4 == -2) {
                    ?? eVar = new e(null);
                    eVar.n = rv7Var.n;
                    eVar.c = new s45(rv7Var, view2, (byte) 14);
                    rv7Var.presentFragment((e) eVar);
                    return;
                } else if (tacVar2.a == 5 && i4 >= 0 && i4 < rv7Var.f.length) {
                    if (!sc6.a0 ? floatValue >= view2.getMeasuredWidth() - gl.M(76.0f) : floatValue <= gl.M(76.0f)) {
                        if (rv7Var.f[tacVar2.d].isEmpty()) {
                            ((pq7) view2).setChecked(true);
                            rv7Var.f[tacVar2.d].add(new qv7(0, 1439));
                            rv7Var.X(tacVar2.d);
                        } else {
                            rv7Var.f[tacVar2.d].clear();
                            ((pq7) view2).setChecked(false);
                        }
                        ((pq7) view2).setValue(rv7.b0(rv7Var.f[tacVar2.d]));
                        rv7Var.Y(true);
                        return;
                    }
                    int i5 = (tacVar2.d + 6) % 7;
                    int i6 = 0;
                    for (int i7 = 0; i7 < rv7Var.f[i5].size(); i7++) {
                        if (((qv7) rv7Var.f[i5].get(i7)).b > i6) {
                            i6 = ((qv7) rv7Var.f[i5].get(i7)).b;
                        }
                    }
                    int max = Math.max(0, i6 - 1439);
                    int i8 = (tacVar2.d + 1) % 7;
                    int i9 = 1440;
                    for (int i10 = 0; i10 < rv7Var.f[i8].size(); i10++) {
                        if (((qv7) rv7Var.f[i8].get(i10)).a < i9) {
                            i9 = ((qv7) rv7Var.f[i8].get(i10)).a;
                        }
                    }
                    int i11 = i9 + 1439;
                    CharSequence charSequence = tacVar2.m;
                    ArrayList arrayList = rv7Var.f[tacVar2.d];
                    int i12 = 0;
                    for (int i13 = 0; i13 < 7; i13++) {
                        ArrayList arrayList2 = rv7Var.f[i13];
                        if (arrayList2 != null) {
                            i12 = Math.max(1, arrayList2.size()) + i12;
                        }
                    }
                    tv7 tv7Var = new tv7(charSequence, arrayList, max, i11, 28 - i12);
                    tv7Var.f = new vi7(rv7Var, (byte) 16);
                    tv7Var.h = new an7(rv7Var, tacVar2, (byte) 16);
                    rv7Var.presentFragment(tv7Var);
                    return;
                } else {
                    return;
                }
            default:
                final tv7 tv7Var2 = (tv7) obj3;
                tac tacVar3 = (tac) obj;
                final View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                int i14 = tv7Var2.c;
                int i15 = tv7Var2.d;
                ArrayList arrayList3 = tv7Var2.b;
                int i16 = tacVar3.d;
                if (i16 == -1) {
                    tv7Var2.r = !tv7Var2.r;
                    arrayList3.clear();
                    if (tv7Var2.r) {
                        arrayList3.add(new qv7(0, 1439));
                    }
                    lnb lnbVar = (lnb) view3;
                    boolean z2 = tv7Var2.r;
                    tacVar3.e = z2;
                    lnbVar.setChecked(z2);
                    boolean z3 = tv7Var2.r;
                    if (z3) {
                        i2 = pqb.f6;
                    } else {
                        i2 = pqb.e6;
                    }
                    lnbVar.b(pqb.w0(null, i2, false), z3);
                    tv7Var2.n.g3.O(true);
                    vi7 vi7Var = tv7Var2.f;
                    if (vi7Var != null) {
                        vi7Var.run();
                        return;
                    }
                    return;
                } else if (i16 == -2) {
                    if (!arrayList3.isEmpty() && !tv7Var2.X()) {
                        int i17 = ((qv7) b00.g(1, arrayList3)).b;
                        int j = Utilities.j(i17 + 30, i15 - 1, i14);
                        arrayList3.add(new qv7(j, Utilities.j((i17 + 1560) / 2, i15, j + 1)));
                    } else {
                        if (tv7Var2.X()) {
                            arrayList3.clear();
                        }
                        int j2 = Utilities.j(480, i15 - 1, i14);
                        arrayList3.add(new qv7(j2, Utilities.j(1200, i15, j2 + 1)));
                    }
                    vi7 vi7Var2 = tv7Var2.f;
                    if (vi7Var2 != null) {
                        vi7Var2.run();
                    }
                    tv7Var2.n.g3.O(true);
                    return;
                } else if (tacVar3.a == 3 && (i = i16 / 3) >= 0 && i < arrayList3.size()) {
                    int i18 = i - 1;
                    if (i18 >= 0) {
                        qv7Var = (qv7) arrayList3.get(i18);
                    } else {
                        qv7Var = null;
                    }
                    final qv7 qv7Var3 = (qv7) arrayList3.get(i);
                    int i19 = i + 1;
                    if (i19 < arrayList3.size()) {
                        qv7Var2 = (qv7) arrayList3.get(i19);
                    } else {
                        qv7Var2 = null;
                    }
                    int i20 = tacVar3.d % 3;
                    if (i20 == 0) {
                        Activity parentActivity = tv7Var2.getParentActivity();
                        String M0 = sc6.M0(2131752723, null);
                        int i21 = qv7Var3.a;
                        if (qv7Var != null) {
                            i14 = qv7Var.b + 1;
                        }
                        ij.U(parentActivity, M0, i21, i14, qv7Var3.b - 1, new gfc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                qv7 qv7Var4 = qv7Var3;
                                View view4 = view3;
                                tv7 tv7Var3 = tv7Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean Y = tv7Var3.Y();
                                        int intValue = num4.intValue();
                                        qv7Var4.a = intValue;
                                        ((hnb) view4).w(qv7.a(intValue), true);
                                        if (Y != tv7Var3.Y()) {
                                            tv7Var3.n.g3.O(true);
                                        }
                                        vi7 vi7Var3 = tv7Var3.f;
                                        if (vi7Var3 != null) {
                                            vi7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean Y2 = tv7Var3.Y();
                                        int intValue2 = num4.intValue();
                                        qv7Var4.b = intValue2;
                                        ((hnb) view4).w(qv7.a(intValue2), true);
                                        if (Y2 != tv7Var3.Y()) {
                                            tv7Var3.n.g3.O(true);
                                        }
                                        vi7 vi7Var4 = tv7Var3.f;
                                        if (vi7Var4 != null) {
                                            vi7Var4.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i20 == 1) {
                        Activity parentActivity2 = tv7Var2.getParentActivity();
                        String M02 = sc6.M0(2131752729, null);
                        int i22 = qv7Var3.b;
                        int i23 = qv7Var3.a + 1;
                        if (qv7Var2 != null) {
                            i15 = qv7Var2.a - 1;
                        }
                        ij.U(parentActivity2, M02, i22, i23, i15, new gfc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                qv7 qv7Var4 = qv7Var3;
                                View view4 = view3;
                                tv7 tv7Var3 = tv7Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean Y = tv7Var3.Y();
                                        int intValue = num4.intValue();
                                        qv7Var4.a = intValue;
                                        ((hnb) view4).w(qv7.a(intValue), true);
                                        if (Y != tv7Var3.Y()) {
                                            tv7Var3.n.g3.O(true);
                                        }
                                        vi7 vi7Var3 = tv7Var3.f;
                                        if (vi7Var3 != null) {
                                            vi7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean Y2 = tv7Var3.Y();
                                        int intValue2 = num4.intValue();
                                        qv7Var4.b = intValue2;
                                        ((hnb) view4).w(qv7.a(intValue2), true);
                                        if (Y2 != tv7Var3.Y()) {
                                            tv7Var3.n.g3.O(true);
                                        }
                                        vi7 vi7Var4 = tv7Var3.f;
                                        if (vi7Var4 != null) {
                                            vi7Var4.run();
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
                            arrayList3.add(new qv7(0, 1439));
                        }
                        tv7Var2.n.g3.O(true);
                        vi7 vi7Var3 = tv7Var2.f;
                        if (vi7Var3 != null) {
                            vi7Var3.run();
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
    public final Object m(cz6 cz6Var, by6 by6Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                q07 q07Var = (q07) obj;
                if (cz6Var.i()) {
                    return cp5.b;
                }
                cz6Var.t();
                q07Var.d(cz6Var.t, by6Var);
                w07.W(cz6Var, by6Var, i, new tca(0));
                return cp5.b;
            default:
                return cz6Var.o(by6Var, op5.u((ju6) obj), -1, -9223372036854775807L);
        }
    }

    @Override
    public final void p(int i) {
        nr7 nr7Var = (nr7) this.b;
        if (nr7Var.f == null && !nr7Var.h.e()) {
            nr7Var.n.c.c();
        }
        nr7Var.f();
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        ((jn6) this.b).a0();
    }

    @Override
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (z && !TextUtils.isEmpty(musicPlayerService.n)) {
            y57 y57Var = MediaController.z().v0;
            if (y57Var != null) {
                musicPlayerService.a(y57Var, true);
            }
            musicPlayerService.n = null;
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        ip9 ip9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ((pr7) obj).run();
                return;
            case 23:
                vr7 vr7Var = ((sr7) obj).b;
                SparseArray sparseArray = vr7Var.J;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    tr7 tr7Var = (tr7) sparseArray.valueAt(i2);
                    TLRPC.Document document = tr7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        gp9 gp9Var = vr7Var.getMediaDataController().A0;
                        TLRPC.Document document2 = tr7Var.e;
                        ArrayList arrayList2 = gp9Var.e;
                        if (document2 != null) {
                            if (!gp9Var.f) {
                                gp9Var.f(true);
                                gp9Var.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((fp9) arrayList2.get(i3)).a != null && ((fp9) arrayList2.get(i3)).a.id == document2.id) {
                                        arrayList2.remove(i3);
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    if (tr7Var.g != null && (ip9Var = (ip9) vr7Var.getMediaDataController().a0.get(tr7Var.g)) != null) {
                        ip9Var.c = true;
                        ip9Var.a();
                        int i4 = ip9Var.a;
                        tc4 H = tc4.H(i4);
                        String str = ip9Var.b;
                        H.b(str, false);
                        ot6.d0(i4).k1(str, null, true);
                    }
                    if (tr7Var == vr7Var.H) {
                        vr7Var.N = null;
                        vr7Var.H = (tr7) vr7Var.b.get(0);
                        vr7Var.I = true;
                    }
                    vr7Var.a.remove(tr7Var);
                    vr7Var.c.remove(tr7Var);
                }
                vr7Var.getMediaDataController().A0.h();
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
                    vr7Var.getConnectionsManager().sendRequest(saveringtone, new gf2((byte) 0));
                }
                vr7Var.b0();
                vr7Var.g0();
                vr7Var.e.f();
                hdVar.dismiss();
                return;
            case 28:
                ((ty7) obj).a.d2.p();
                return;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                kha.r = "";
                kha.w = false;
                kha.x();
                passcodeActivity.getMediaDataController().o();
                int childCount = passcodeActivity.c.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i6);
                        if (childAt instanceof gpb) {
                            nrb.X(((gpb) childAt).getTextView(), pqb.E6, null);
                        } else {
                            i6++;
                        }
                    }
                }
                ep7.e().k(51, new Object[0]);
                passcodeActivity.finishFragment();
                return;
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        h87 h87Var = (h87) this.b;
        if (z) {
            long j = i;
            if (h87Var.w1 != j) {
                h87Var.w1 = j;
                h87Var.q1.setText(h87.G0(j));
            }
            h87Var.F0(true);
        }
    }

    public gn6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void v0(float f, int i) {
    }

    @Override
    public final void z(int i, Drawable drawable) {
    }
}
