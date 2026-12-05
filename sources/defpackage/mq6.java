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
public final class mq6 implements sa4, zm4, jfb, f27, kv2, x37, u37, NativeLifecycleLock.NativeDisposer, jd9, pj, gn7, cp6, dkc, qr5, i2a, nd, pgc, jd1, fy4 {
    public final byte a;
    public final Object b;

    public mq6(bga bgaVar) {
        this.a = (byte) 3;
        Bundle bundle = Bundle.EMPTY;
        this.b = bgaVar;
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        ((pq6) this.b).c0();
    }

    @Override
    public final boolean D1(int i) {
        return true;
    }

    @Override
    public final lm6 E0() {
        return null;
    }

    @Override
    public final void a(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override
    public final void accept(Object obj) {
        ((bn8) obj).c((bm8) this.b);
    }

    @Override
    public final void b(e17 e17Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                Bundle bundle = Bundle.EMPTY;
                e17Var.a(i, (bga) obj);
                return;
            default:
                e17Var.f(i, (mm8) obj);
                return;
        }
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (z && !TextUtils.isEmpty(musicPlayerService.n)) {
            e97 e97Var = MediaController.z().v0;
            if (e97Var != null) {
                musicPlayerService.a(e97Var, true);
            }
            musicPlayerService.n = null;
        }
    }

    @Override
    public final boolean c(int i, View view) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                final nb7 nb7Var = (nb7) obj;
                if (i >= nb7Var.J && i < nb7Var.K) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final e97 e97Var = (e97) nb7Var.y.get(i - nb7Var.J);
                    final long B0 = e97.B0(e97Var.k);
                    final boolean D = uh3.D(B0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nb7Var.getResourceProvider(), nb7Var.getParentActivity());
                    if (e97Var.x4()) {
                        if (D) {
                            i2 = 2131747460;
                        } else {
                            i2 = 2131747485;
                        }
                        arrayList.add(ag6.M0(i2, null));
                        if (D) {
                            i3 = 2131232274;
                        } else {
                            i3 = 2131232096;
                        }
                        arrayList3.add(Integer.valueOf(i3));
                    } else {
                        a10.s(null, 2131743143, arrayList, 2131232263, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = pl.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i4 = 0; i4 < size; i4++) {
                        iArr[i4] = ((Integer) arrayList3.get(i4)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                        @Override
                        public final void onClick(DialogInterface dialogInterface, int i5) {
                            e ga;
                            e97 e97Var2 = e97Var;
                            boolean x4 = e97Var2.x4();
                            e eVar = nb7.this;
                            boolean z = D;
                            long j = B0;
                            if (x4) {
                                if (z) {
                                    ga = ProfileActivity.Q2(j);
                                } else {
                                    ga = bw1.ga(j);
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
                            bundle.putInt("message_id", e97Var2.f1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new bw1(bundle));
                            }
                        }
                    };
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.Q = charSequenceArr;
                    qdVar.R = iArr;
                    qdVar.N = onClickListener;
                    nb7Var.showDialog(qdVar);
                }
                return false;
            default:
                iw7 iw7Var = (iw7) obj;
                if (view instanceof hw7) {
                    hw7 hw7Var = (hw7) view;
                    iw7Var.c0(hw7Var.e);
                    hw7Var.performHapticFeedback(0);
                }
                return false;
        }
    }

    @Override
    public final lm6 c1() {
        return null;
    }

    @Override
    public final void d(bn8 bn8Var, f17 f17Var) {
        ((kv2) this.b).accept(bn8Var);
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
    public final Object e(Object obj, Object obj2) {
        return a1f.b((List) ((Collection) obj2), new yo6(((tn7) this.b).f, obj));
    }

    @Override
    public final Bitmap f(BitmapFactory.Options options) {
        ws6 ws6Var = (ws6) this.b;
        String str = ws6Var.i;
        if (str == null) {
            str = ws6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final void g(float f) {
        mr6 mr6Var = (mr6) this.b;
        pmc pmcVar = mr6Var.f1.b;
        if (pmcVar.f != f) {
            pmcVar.f = f;
            pmcVar.c(false);
        }
        mr6Var.G0(mr6Var.d0);
    }

    @Override
    public final long get() {
        return ((qj4) this.b).B();
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        a08 a08Var;
        a08 a08Var2;
        int i2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 15:
                xhb xhbVar = (xhb) obj3;
                rfc rfcVar = (rfc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                int i3 = rfcVar.d;
                lfb lfbVar = (lfb) rfcVar.H;
                xhbVar.d(false, true);
                bjb bjbVar = xhbVar.P;
                if (lfbVar != bjbVar.L1 && !bjbVar.Y1) {
                    bjbVar.e1.setSelected(i3);
                    bjbVar.Y1 = true;
                    yi7 yi7Var = new yi7(bjbVar, i3, (byte) 26);
                    fib fibVar = bjbVar.w1;
                    lfb lfbVar2 = bjbVar.L1;
                    if (fibVar != null && lfbVar2 != null) {
                        if (!fibVar.t0()) {
                            yi7Var.run();
                            return;
                        }
                        lfbVar2.f();
                        Utilities.g.b(new uca(bjbVar, fibVar, lfbVar2.i0, lfbVar2.j0, lfbVar2, fibVar.I0.getPainting().E, fibVar.t0(), yi7Var, (byte) 2));
                        return;
                    }
                    yi7Var.run();
                    return;
                }
                return;
            case 23:
                b08 b08Var = (b08) obj3;
                rfc rfcVar2 = (rfc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                float floatValue = ((Float) serializable).floatValue();
                Float f3 = (Float) serializable2;
                int i4 = rfcVar2.d;
                if (i4 == -1) {
                    boolean z = !b08Var.d;
                    b08Var.d = z;
                    ((hsb) view2).setChecked(z);
                    b08Var.a.g3.O(true);
                    b08Var.a0(true);
                    return;
                } else if (i4 == -2) {
                    ?? eVar = new e(null);
                    eVar.n = b08Var.n;
                    eVar.c = new d75(b08Var, view2, (byte) 15);
                    b08Var.presentFragment((e) eVar);
                    return;
                } else if (rfcVar2.a == 5 && i4 >= 0 && i4 < b08Var.f.length) {
                    if (!ag6.a0 ? floatValue >= view2.getMeasuredWidth() - pl.M(76.0f) : floatValue <= pl.M(76.0f)) {
                        if (b08Var.f[rfcVar2.d].isEmpty()) {
                            ((cv7) view2).setChecked(true);
                            b08Var.f[rfcVar2.d].add(new a08(0, 1439));
                            b08Var.Z(rfcVar2.d);
                        } else {
                            b08Var.f[rfcVar2.d].clear();
                            ((cv7) view2).setChecked(false);
                        }
                        ((cv7) view2).setValue(b08.d0(b08Var.f[rfcVar2.d]));
                        b08Var.a0(true);
                        return;
                    }
                    int i5 = (rfcVar2.d + 6) % 7;
                    int i6 = 0;
                    for (int i7 = 0; i7 < b08Var.f[i5].size(); i7++) {
                        if (((a08) b08Var.f[i5].get(i7)).b > i6) {
                            i6 = ((a08) b08Var.f[i5].get(i7)).b;
                        }
                    }
                    int max = Math.max(0, i6 - 1439);
                    int i8 = (rfcVar2.d + 1) % 7;
                    int i9 = 1440;
                    for (int i10 = 0; i10 < b08Var.f[i8].size(); i10++) {
                        if (((a08) b08Var.f[i8].get(i10)).a < i9) {
                            i9 = ((a08) b08Var.f[i8].get(i10)).a;
                        }
                    }
                    int i11 = i9 + 1439;
                    CharSequence charSequence = rfcVar2.m;
                    ArrayList arrayList = b08Var.f[rfcVar2.d];
                    int i12 = 0;
                    for (int i13 = 0; i13 < 7; i13++) {
                        ArrayList arrayList2 = b08Var.f[i13];
                        if (arrayList2 != null) {
                            i12 = Math.max(1, arrayList2.size()) + i12;
                        }
                    }
                    d08 d08Var = new d08(charSequence, arrayList, max, i11, 28 - i12);
                    d08Var.f = new ob7(b08Var, (byte) 24);
                    d08Var.h = new mj7(b08Var, rfcVar2, (byte) 27);
                    b08Var.presentFragment(d08Var);
                    return;
                } else {
                    return;
                }
            default:
                final d08 d08Var2 = (d08) obj3;
                rfc rfcVar3 = (rfc) obj;
                final View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                int i14 = d08Var2.c;
                int i15 = d08Var2.d;
                ArrayList arrayList3 = d08Var2.b;
                int i16 = rfcVar3.d;
                if (i16 == -1) {
                    d08Var2.r = !d08Var2.r;
                    arrayList3.clear();
                    if (d08Var2.r) {
                        arrayList3.add(new a08(0, 1439));
                    }
                    hsb hsbVar = (hsb) view3;
                    boolean z2 = d08Var2.r;
                    rfcVar3.e = z2;
                    hsbVar.setChecked(z2);
                    boolean z3 = d08Var2.r;
                    if (z3) {
                        i2 = lvb.f6;
                    } else {
                        i2 = lvb.e6;
                    }
                    hsbVar.b(lvb.w0(null, i2, false), z3);
                    d08Var2.n.g3.O(true);
                    ob7 ob7Var = d08Var2.f;
                    if (ob7Var != null) {
                        ob7Var.run();
                        return;
                    }
                    return;
                } else if (i16 == -2) {
                    if (!arrayList3.isEmpty() && !d08Var2.Z()) {
                        int i17 = ((a08) a10.g(1, arrayList3)).b;
                        int j = Utilities.j(i17 + 30, i15 - 1, i14);
                        arrayList3.add(new a08(j, Utilities.j((i17 + 1560) / 2, i15, j + 1)));
                    } else {
                        if (d08Var2.Z()) {
                            arrayList3.clear();
                        }
                        int j2 = Utilities.j(480, i15 - 1, i14);
                        arrayList3.add(new a08(j2, Utilities.j(1200, i15, j2 + 1)));
                    }
                    ob7 ob7Var2 = d08Var2.f;
                    if (ob7Var2 != null) {
                        ob7Var2.run();
                    }
                    d08Var2.n.g3.O(true);
                    return;
                } else if (rfcVar3.a == 3 && (i = i16 / 3) >= 0 && i < arrayList3.size()) {
                    int i18 = i - 1;
                    if (i18 >= 0) {
                        a08Var = (a08) arrayList3.get(i18);
                    } else {
                        a08Var = null;
                    }
                    final a08 a08Var3 = (a08) arrayList3.get(i);
                    int i19 = i + 1;
                    if (i19 < arrayList3.size()) {
                        a08Var2 = (a08) arrayList3.get(i19);
                    } else {
                        a08Var2 = null;
                    }
                    int i20 = rfcVar3.d % 3;
                    if (i20 == 0) {
                        Activity parentActivity = d08Var2.getParentActivity();
                        String M0 = ag6.M0(2131752723, null);
                        int i21 = a08Var3.a;
                        if (a08Var != null) {
                            i14 = a08Var.b + 1;
                        }
                        rj.U(parentActivity, M0, i21, i14, a08Var3.b - 1, new fkc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                a08 a08Var4 = a08Var3;
                                View view4 = view3;
                                d08 d08Var3 = d08Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean a0 = d08Var3.a0();
                                        int intValue = num4.intValue();
                                        a08Var4.a = intValue;
                                        ((dsb) view4).w(a08.a(intValue), true);
                                        if (a0 != d08Var3.a0()) {
                                            d08Var3.n.g3.O(true);
                                        }
                                        ob7 ob7Var3 = d08Var3.f;
                                        if (ob7Var3 != null) {
                                            ob7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean a02 = d08Var3.a0();
                                        int intValue2 = num4.intValue();
                                        a08Var4.b = intValue2;
                                        ((dsb) view4).w(a08.a(intValue2), true);
                                        if (a02 != d08Var3.a0()) {
                                            d08Var3.n.g3.O(true);
                                        }
                                        ob7 ob7Var4 = d08Var3.f;
                                        if (ob7Var4 != null) {
                                            ob7Var4.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i20 == 1) {
                        Activity parentActivity2 = d08Var2.getParentActivity();
                        String M02 = ag6.M0(2131752729, null);
                        int i22 = a08Var3.b;
                        int i23 = a08Var3.a + 1;
                        if (a08Var2 != null) {
                            i15 = a08Var2.a - 1;
                        }
                        rj.U(parentActivity2, M02, i22, i23, i15, new fkc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                a08 a08Var4 = a08Var3;
                                View view4 = view3;
                                d08 d08Var3 = d08Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean a0 = d08Var3.a0();
                                        int intValue = num4.intValue();
                                        a08Var4.a = intValue;
                                        ((dsb) view4).w(a08.a(intValue), true);
                                        if (a0 != d08Var3.a0()) {
                                            d08Var3.n.g3.O(true);
                                        }
                                        ob7 ob7Var3 = d08Var3.f;
                                        if (ob7Var3 != null) {
                                            ob7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean a02 = d08Var3.a0();
                                        int intValue2 = num4.intValue();
                                        a08Var4.b = intValue2;
                                        ((dsb) view4).w(a08.a(intValue2), true);
                                        if (a02 != d08Var3.a0()) {
                                            d08Var3.n.g3.O(true);
                                        }
                                        ob7 ob7Var4 = d08Var3.f;
                                        if (ob7Var4 != null) {
                                            ob7Var4.run();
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
                            arrayList3.add(new a08(0, 1439));
                        }
                        d08Var2.n.g3.O(true);
                        ob7 ob7Var3 = d08Var2.f;
                        if (ob7Var3 != null) {
                            ob7Var3.run();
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
    public final void k() {
        float f;
        fib fibVar = (fib) this.b;
        TextView textView = fibVar.i1;
        boolean a = fibVar.x0.a();
        ImageView imageView = fibVar.h1;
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
    public final Object l(g27 g27Var, f17 f17Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                u37 u37Var = (u37) obj;
                if (g27Var.i()) {
                    return fs5.b;
                }
                g27Var.t();
                u37Var.d(g27Var.t, f17Var);
                a47.W(g27Var, f17Var, i, new aha(0));
                return fs5.b;
            default:
                return g27Var.o(f17Var, rs5.u((nx6) obj), -1, -9223372036854775807L);
        }
    }

    @Override
    public final Object m(Object obj) {
        yl7 yl7Var = (yl7) obj;
        return Float.valueOf(((zn4) this.b).a / 100.0f);
    }

    @Override
    public final void n(qd qdVar, int i) {
        ot9 ot9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 20:
                ((cw7) obj).run();
                return;
            case 22:
                iw7 iw7Var = ((fw7) obj).b;
                SparseArray sparseArray = iw7Var.J;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    gw7 gw7Var = (gw7) sparseArray.valueAt(i2);
                    TLRPC.Document document = gw7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        nt9 nt9Var = iw7Var.getMediaDataController().A0;
                        TLRPC.Document document2 = gw7Var.e;
                        ArrayList arrayList2 = nt9Var.e;
                        if (document2 != null) {
                            if (!nt9Var.f) {
                                nt9Var.f(true);
                                nt9Var.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((mt9) arrayList2.get(i3)).a != null && ((mt9) arrayList2.get(i3)).a.id == document2.id) {
                                        arrayList2.remove(i3);
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    if (gw7Var.g != null && (ot9Var = (ot9) iw7Var.getMediaDataController().a0.get(gw7Var.g)) != null) {
                        ot9Var.c = true;
                        ot9Var.a();
                        int i4 = ot9Var.a;
                        ze4 H = ze4.H(i4);
                        String str = ot9Var.b;
                        H.b(str, false);
                        sw6.d0(i4).k1(str, null, true);
                    }
                    if (gw7Var == iw7Var.H) {
                        iw7Var.N = null;
                        iw7Var.H = (gw7) iw7Var.b.get(0);
                        iw7Var.I = true;
                    }
                    iw7Var.a.remove(gw7Var);
                    iw7Var.c.remove(gw7Var);
                }
                iw7Var.getMediaDataController().A0.h();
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
                    iw7Var.getConnectionsManager().sendRequest(saveringtone, new ng2((byte) 0));
                }
                iw7Var.d0();
                iw7Var.i0();
                iw7Var.e.f();
                qdVar.dismiss();
                return;
            case 27:
                ((c38) obj).a.n2.p();
                return;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                tla.q = "";
                tla.v = false;
                tla.x();
                passcodeActivity.getMediaDataController().o();
                int childCount = passcodeActivity.c.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i6);
                        if (childAt instanceof bub) {
                            jwb.X(((bub) childAt).getTextView(), lvb.E6, null);
                        } else {
                            i6++;
                        }
                    }
                }
                rt7.e().k(53, new Object[0]);
                passcodeActivity.finishFragment();
                return;
        }
    }

    @Override
    public final void o(int i) {
        aw7 aw7Var = (aw7) this.b;
        if (aw7Var.f == null && !aw7Var.h.e()) {
            aw7Var.n.c.c();
        }
        aw7Var.f();
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        pb7 pb7Var = (pb7) this.b;
        if (z) {
            long j = i;
            if (pb7Var.s1 != j) {
                pb7Var.s1 = j;
                pb7Var.m1.setText(pb7.A0(j));
            }
            pb7Var.z0(true);
        }
    }

    public mq6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void Y1(ArrayList arrayList) {
    }

    @Override
    public final void J(float f, int i) {
    }

    @Override
    public final void z0(int i, Drawable drawable) {
    }
}
