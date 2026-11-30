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
public final class fp6 implements yk4, xbb, c07, xt2, u17, r17, NativeLifecycleLock.NativeDisposer, ha9, hj, fl7, an6, lgc, rp5, qu7, iz9, fd, ycc, lc1, fw4 {
    public final byte a;
    public final Object b;

    public fp6(ada adaVar) {
        this.a = (byte) 2;
        Bundle bundle = Bundle.EMPTY;
        this.b = adaVar;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final ik6 D0() {
        return null;
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        ep7 ep7Var = (ep7) this.b;
        os5 I0 = hl.I0(a7dVar, false);
        ep7Var.G = I0.d;
        ep7Var.P = a7dVar.a.f(8).d;
        view.setPadding(I0.a, view.getPaddingTop(), I0.c, 0);
        ep7Var.b1(false);
        view.post(new ko7(ep7Var, (byte) 1));
        return a7d.b;
    }

    @Override
    public final ik6 Z0() {
        return null;
    }

    @Override
    public final void a(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override
    public final void accept(Object obj) {
        ((yj8) obj).c((yi8) this.b);
    }

    @Override
    public final void b(bz6 bz6Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                Bundle bundle = Bundle.EMPTY;
                bz6Var.a(i, (ada) obj);
                return;
            default:
                bz6Var.f(i, (jj8) obj);
                return;
        }
    }

    @Override
    public final Object c(Object obj, Object obj2) {
        return gxe.b((List) ((Collection) obj2), new wm6(((sl7) this.b).f, obj));
    }

    @Override
    public final boolean d(int i, View view) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                final i97 i97Var = (i97) obj;
                if (i >= i97Var.J && i < i97Var.K) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final a77 a77Var = (a77) i97Var.y.get(i - i97Var.J);
                    final long B0 = a77.B0(a77Var.k);
                    final boolean D = ig3.D(B0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, i97Var.getResourceProvider(), i97Var.getParentActivity());
                    if (a77Var.w4()) {
                        if (D) {
                            i2 = 2131747505;
                        } else {
                            i2 = 2131747530;
                        }
                        arrayList.add(xd6.M0(i2, null));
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
                    Typeface typeface = hl.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i4 = 0; i4 < size; i4++) {
                        iArr[i4] = ((Integer) arrayList3.get(i4)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                        @Override
                        public final void onClick(DialogInterface dialogInterface, int i5) {
                            e fa;
                            a77 a77Var2 = a77Var;
                            boolean w4 = a77Var2.w4();
                            e eVar = i97.this;
                            boolean z = D;
                            long j = B0;
                            if (w4) {
                                if (z) {
                                    fa = ProfileActivity.P2(j);
                                } else {
                                    fa = cv1.fa(j);
                                }
                                eVar.presentFragment(fa);
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (z) {
                                bundle.putLong("user_id", j);
                            } else {
                                bundle.putLong("chat_id", -j);
                            }
                            bundle.putInt("message_id", a77Var2.e1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new cv1(bundle));
                            }
                        }
                    };
                    id idVar = alertDialog$Builder.a;
                    idVar.Q = charSequenceArr;
                    idVar.R = iArr;
                    idVar.N = onClickListener;
                    i97Var.showDialog(idVar);
                }
                return false;
            default:
                dt7 dt7Var = (dt7) obj;
                if (view instanceof ct7) {
                    ct7 ct7Var = (ct7) view;
                    dt7Var.b0(ct7Var.e);
                    ct7Var.performHapticFeedback(0);
                }
                return false;
        }
    }

    @Override
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                ((MediaSource) obj).lambda$dispose$2(j);
                return;
            default:
                MediaStream.j((MediaStream) obj, j);
                return;
        }
    }

    @Override
    public final void e(yj8 yj8Var, cz6 cz6Var) {
        ((xt2) this.b).accept(yj8Var);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        xw7 xw7Var;
        xw7 xw7Var2;
        int i2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 14:
                meb mebVar = (meb) obj3;
                acc accVar = (acc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                int i3 = accVar.d;
                zbb zbbVar = (zbb) accVar.H;
                mebVar.d(false, true);
                qfb qfbVar = mebVar.P;
                if (zbbVar != qfbVar.L1 && !qfbVar.Y1) {
                    qfbVar.e1.setSelected(i3);
                    qfbVar.Y1 = true;
                    yg7 yg7Var = new yg7(qfbVar, i3, (byte) 21);
                    ueb uebVar = qfbVar.w1;
                    zbb zbbVar2 = qfbVar.L1;
                    if (uebVar != null && zbbVar2 != null) {
                        if (!uebVar.r0()) {
                            yg7Var.run();
                            return;
                        }
                        zbbVar2.f();
                        Utilities.g.c(new t9a(qfbVar, uebVar, zbbVar2.i0, zbbVar2.j0, zbbVar2, uebVar.E0.getPainting().E, uebVar.r0(), yg7Var, (byte) 2));
                        return;
                    }
                    yg7Var.run();
                    return;
                }
                return;
            case 23:
                yw7 yw7Var = (yw7) obj3;
                acc accVar2 = (acc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                float floatValue = ((Float) serializable).floatValue();
                Float f3 = (Float) serializable2;
                int i4 = accVar2.d;
                if (i4 == -1) {
                    boolean z = !yw7Var.d;
                    yw7Var.d = z;
                    ((tob) view2).setChecked(z);
                    yw7Var.a.g3.O(true);
                    yw7Var.Z(true);
                    return;
                } else if (i4 == -2) {
                    ?? eVar = new e(null);
                    eVar.n = yw7Var.n;
                    eVar.c = new c55(yw7Var, view2, (byte) 15);
                    yw7Var.presentFragment((e) eVar);
                    return;
                } else if (accVar2.a == 5 && i4 >= 0 && i4 < yw7Var.f.length) {
                    if (!xd6.a0 ? floatValue >= view2.getMeasuredWidth() - hl.M(76.0f) : floatValue <= hl.M(76.0f)) {
                        if (yw7Var.f[accVar2.d].isEmpty()) {
                            ((wr7) view2).setChecked(true);
                            yw7Var.f[accVar2.d].add(new xw7(0, 1439));
                            yw7Var.Y(accVar2.d);
                        } else {
                            yw7Var.f[accVar2.d].clear();
                            ((wr7) view2).setChecked(false);
                        }
                        ((wr7) view2).setValue(yw7.c0(yw7Var.f[accVar2.d]));
                        yw7Var.Z(true);
                        return;
                    }
                    int i5 = (accVar2.d + 6) % 7;
                    int i6 = 0;
                    for (int i7 = 0; i7 < yw7Var.f[i5].size(); i7++) {
                        if (((xw7) yw7Var.f[i5].get(i7)).b > i6) {
                            i6 = ((xw7) yw7Var.f[i5].get(i7)).b;
                        }
                    }
                    int max = Math.max(0, i6 - 1439);
                    int i8 = (accVar2.d + 1) % 7;
                    int i9 = 1440;
                    for (int i10 = 0; i10 < yw7Var.f[i8].size(); i10++) {
                        if (((xw7) yw7Var.f[i8].get(i10)).a < i9) {
                            i9 = ((xw7) yw7Var.f[i8].get(i10)).a;
                        }
                    }
                    int i11 = i9 + 1439;
                    CharSequence charSequence = accVar2.m;
                    ArrayList arrayList = yw7Var.f[accVar2.d];
                    int i12 = 0;
                    for (int i13 = 0; i13 < 7; i13++) {
                        ArrayList arrayList2 = yw7Var.f[i13];
                        if (arrayList2 != null) {
                            i12 = Math.max(1, arrayList2.size()) + i12;
                        }
                    }
                    ax7 ax7Var = new ax7(charSequence, arrayList, max, i11, 28 - i12);
                    ax7Var.f = new qg7(yw7Var, (byte) 17);
                    ax7Var.h = new co7(yw7Var, accVar2, (byte) 17);
                    yw7Var.presentFragment(ax7Var);
                    return;
                } else {
                    return;
                }
            default:
                final ax7 ax7Var2 = (ax7) obj3;
                acc accVar3 = (acc) obj;
                final View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                int i14 = ax7Var2.c;
                int i15 = ax7Var2.d;
                ArrayList arrayList3 = ax7Var2.b;
                int i16 = accVar3.d;
                if (i16 == -1) {
                    ax7Var2.r = !ax7Var2.r;
                    arrayList3.clear();
                    if (ax7Var2.r) {
                        arrayList3.add(new xw7(0, 1439));
                    }
                    tob tobVar = (tob) view3;
                    boolean z2 = ax7Var2.r;
                    accVar3.e = z2;
                    tobVar.setChecked(z2);
                    boolean z3 = ax7Var2.r;
                    if (z3) {
                        i2 = xrb.f6;
                    } else {
                        i2 = xrb.e6;
                    }
                    tobVar.b(xrb.w0(null, i2, false), z3);
                    ax7Var2.n.g3.O(true);
                    qg7 qg7Var = ax7Var2.f;
                    if (qg7Var != null) {
                        qg7Var.run();
                        return;
                    }
                    return;
                } else if (i16 == -2) {
                    if (!arrayList3.isEmpty() && !ax7Var2.Y()) {
                        int i17 = ((xw7) b00.g(1, arrayList3)).b;
                        int j = Utilities.j(i17 + 30, i15 - 1, i14);
                        arrayList3.add(new xw7(j, Utilities.j((i17 + 1560) / 2, i15, j + 1)));
                    } else {
                        if (ax7Var2.Y()) {
                            arrayList3.clear();
                        }
                        int j2 = Utilities.j(480, i15 - 1, i14);
                        arrayList3.add(new xw7(j2, Utilities.j(1200, i15, j2 + 1)));
                    }
                    qg7 qg7Var2 = ax7Var2.f;
                    if (qg7Var2 != null) {
                        qg7Var2.run();
                    }
                    ax7Var2.n.g3.O(true);
                    return;
                } else if (accVar3.a == 3 && (i = i16 / 3) >= 0 && i < arrayList3.size()) {
                    int i18 = i - 1;
                    if (i18 >= 0) {
                        xw7Var = (xw7) arrayList3.get(i18);
                    } else {
                        xw7Var = null;
                    }
                    final xw7 xw7Var3 = (xw7) arrayList3.get(i);
                    int i19 = i + 1;
                    if (i19 < arrayList3.size()) {
                        xw7Var2 = (xw7) arrayList3.get(i19);
                    } else {
                        xw7Var2 = null;
                    }
                    int i20 = accVar3.d % 3;
                    if (i20 == 0) {
                        Activity parentActivity = ax7Var2.getParentActivity();
                        String M0 = xd6.M0(2131752723, null);
                        int i21 = xw7Var3.a;
                        if (xw7Var != null) {
                            i14 = xw7Var.b + 1;
                        }
                        jj.U(parentActivity, M0, i21, i14, xw7Var3.b - 1, new ngc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                xw7 xw7Var4 = xw7Var3;
                                View view4 = view3;
                                ax7 ax7Var3 = ax7Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean Z = ax7Var3.Z();
                                        int intValue = num4.intValue();
                                        xw7Var4.a = intValue;
                                        ((pob) view4).w(xw7.a(intValue), true);
                                        if (Z != ax7Var3.Z()) {
                                            ax7Var3.n.g3.O(true);
                                        }
                                        qg7 qg7Var3 = ax7Var3.f;
                                        if (qg7Var3 != null) {
                                            qg7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean Z2 = ax7Var3.Z();
                                        int intValue2 = num4.intValue();
                                        xw7Var4.b = intValue2;
                                        ((pob) view4).w(xw7.a(intValue2), true);
                                        if (Z2 != ax7Var3.Z()) {
                                            ax7Var3.n.g3.O(true);
                                        }
                                        qg7 qg7Var4 = ax7Var3.f;
                                        if (qg7Var4 != null) {
                                            qg7Var4.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i20 == 1) {
                        Activity parentActivity2 = ax7Var2.getParentActivity();
                        String M02 = xd6.M0(2131752729, null);
                        int i22 = xw7Var3.b;
                        int i23 = xw7Var3.a + 1;
                        if (xw7Var2 != null) {
                            i15 = xw7Var2.a - 1;
                        }
                        jj.U(parentActivity2, M02, i22, i23, i15, new ngc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                xw7 xw7Var4 = xw7Var3;
                                View view4 = view3;
                                ax7 ax7Var3 = ax7Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean Z = ax7Var3.Z();
                                        int intValue = num4.intValue();
                                        xw7Var4.a = intValue;
                                        ((pob) view4).w(xw7.a(intValue), true);
                                        if (Z != ax7Var3.Z()) {
                                            ax7Var3.n.g3.O(true);
                                        }
                                        qg7 qg7Var3 = ax7Var3.f;
                                        if (qg7Var3 != null) {
                                            qg7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean Z2 = ax7Var3.Z();
                                        int intValue2 = num4.intValue();
                                        xw7Var4.b = intValue2;
                                        ((pob) view4).w(xw7.a(intValue2), true);
                                        if (Z2 != ax7Var3.Z()) {
                                            ax7Var3.n.g3.O(true);
                                        }
                                        qg7 qg7Var4 = ax7Var3.f;
                                        if (qg7Var4 != null) {
                                            qg7Var4.run();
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
                            arrayList3.add(new xw7(0, 1439));
                        }
                        ax7Var2.n.g3.O(true);
                        qg7 qg7Var3 = ax7Var2.f;
                        if (qg7Var3 != null) {
                            qg7Var3.run();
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
    public final void g() {
        float f;
        ueb uebVar = (ueb) this.b;
        TextView textView = uebVar.e1;
        boolean a = uebVar.t0.a();
        ImageView imageView = uebVar.d1;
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
    public final long get() {
        return ((bj4) this.b).w();
    }

    @Override
    public final Bitmap h(BitmapFactory.Options options) {
        uq6 uq6Var = (uq6) this.b;
        String str = uq6Var.i;
        if (str == null) {
            str = uq6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final void j(float f) {
        jp6 jp6Var = (jp6) this.b;
        yic yicVar = jp6Var.f1.b;
        if (yicVar.f != f) {
            yicVar.f = f;
            yicVar.c(false);
        }
        jp6Var.G0(jp6Var.d0);
    }

    @Override
    public final Object k(Object obj) {
        sj7 sj7Var = (sj7) obj;
        return Float.valueOf(((yl4) this.b).a / 100.0f);
    }

    @Override
    public final Object l(d07 d07Var, cz6 cz6Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                r17 r17Var = (r17) obj;
                if (d07Var.i()) {
                    return gq5.b;
                }
                d07Var.t();
                r17Var.e(d07Var.t, cz6Var);
                x17.W(d07Var, cz6Var, i, new zda(0));
                return gq5.b;
            default:
                return d07Var.o(cz6Var, sq5.u((lv6) obj), -1, -9223372036854775807L);
        }
    }

    @Override
    public final void p(int i) {
        vs7 vs7Var = (vs7) this.b;
        if (vs7Var.f == null && !vs7Var.h.e()) {
            vs7Var.n.c.c();
        }
        vs7Var.f();
    }

    @Override
    public final void u(id idVar, int i) {
        pq9 pq9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 20:
                ((xs7) obj).run();
                return;
            case 22:
                dt7 dt7Var = ((at7) obj).b;
                SparseArray sparseArray = dt7Var.J;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    bt7 bt7Var = (bt7) sparseArray.valueAt(i2);
                    TLRPC.Document document = bt7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        nq9 nq9Var = dt7Var.getMediaDataController().A0;
                        TLRPC.Document document2 = bt7Var.e;
                        ArrayList arrayList2 = nq9Var.e;
                        if (document2 != null) {
                            if (!nq9Var.f) {
                                nq9Var.f(true);
                                nq9Var.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((mq9) arrayList2.get(i3)).a != null && ((mq9) arrayList2.get(i3)).a.id == document2.id) {
                                        arrayList2.remove(i3);
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    if (bt7Var.g != null && (pq9Var = (pq9) dt7Var.getMediaDataController().a0.get(bt7Var.g)) != null) {
                        pq9Var.c = true;
                        pq9Var.a();
                        int i4 = pq9Var.a;
                        zc4 H = zc4.H(i4);
                        String str = pq9Var.b;
                        H.b(str, false);
                        qu6.d0(i4).k1(str, null, true);
                    }
                    if (bt7Var == dt7Var.H) {
                        dt7Var.N = null;
                        dt7Var.H = (bt7) dt7Var.b.get(0);
                        dt7Var.I = true;
                    }
                    dt7Var.a.remove(bt7Var);
                    dt7Var.c.remove(bt7Var);
                }
                dt7Var.getMediaDataController().A0.h();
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
                    dt7Var.getConnectionsManager().sendRequest(saveringtone, new hf2((byte) 0));
                }
                dt7Var.c0();
                dt7Var.h0();
                dt7Var.e.f();
                idVar.dismiss();
                return;
            case 27:
                ((a08) obj).a.j2.p();
                return;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                qia.r = "";
                qia.w = false;
                qia.x();
                passcodeActivity.getMediaDataController().o();
                int childCount = passcodeActivity.c.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i6);
                        if (childAt instanceof oqb) {
                            vsb.X(((oqb) childAt).getTextView(), xrb.E6, null);
                        } else {
                            i6++;
                        }
                    }
                }
                lq7.e().k(51, new Object[0]);
                passcodeActivity.finishFragment();
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (z && !TextUtils.isEmpty(musicPlayerService.n)) {
            a77 a77Var = MediaController.z().v0;
            if (a77Var != null) {
                musicPlayerService.a(a77Var, true);
            }
            musicPlayerService.n = null;
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        j97 j97Var = (j97) this.b;
        if (z) {
            long j = i;
            if (j97Var.w1 != j) {
                j97Var.w1 = j;
                j97Var.q1.setText(j97.G0(j));
            }
            j97Var.F0(true);
        }
    }

    public fp6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }
}
