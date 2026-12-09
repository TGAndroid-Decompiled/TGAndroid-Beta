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
public final class dp6 implements ab4, fn4, ngb, p37, uv2, h57, e57, NativeLifecycleLock.NativeDisposer, xe9, bk, to7, pq6, elc, bt5, o3a, vd, qhc, td1 {
    public final byte a;
    public final Object b;

    public dp6(hha hhaVar) {
        this.a = (byte) 4;
        Bundle bundle = Bundle.EMPTY;
        this.b = hhaVar;
    }

    @Override
    public final void A(int i, int i2, boolean z) {
        ad7 ad7Var = (ad7) this.b;
        if (z) {
            long j = i;
            if (ad7Var.s1 != j) {
                ad7Var.s1 = j;
                ad7Var.m1.setText(ad7.A0(j));
            }
            ad7Var.z0(true);
        }
    }

    @Override
    public final void D(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final boolean D1(int i) {
        return true;
    }

    @Override
    public final wn6 E0() {
        return null;
    }

    @Override
    public final wn6 Z0() {
        return null;
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (z && !TextUtils.isEmpty(musicPlayerService.n)) {
            pa7 pa7Var = MediaController.z().v0;
            if (pa7Var != null) {
                musicPlayerService.a(pa7Var, true);
            }
            musicPlayerService.n = null;
        }
    }

    @Override
    public final void accept(Object obj) {
        ((po8) obj).c((pn8) this.b);
    }

    @Override
    public final void b(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override
    public final Object c(Object obj, Object obj2) {
        return z1f.b((List) ((Collection) obj2), new lq6(((gp7) this.b).f, obj));
    }

    @Override
    public final boolean d(int i, View view) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                final zc7 zc7Var = (zc7) obj;
                if (i >= zc7Var.J && i < zc7Var.K) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final pa7 pa7Var = (pa7) zc7Var.y.get(i - zc7Var.J);
                    final long B0 = pa7.B0(pa7Var.k);
                    final boolean D = gi3.D(B0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zc7Var.getResourceProvider(), zc7Var.getParentActivity());
                    if (pa7Var.x4()) {
                        if (D) {
                            i2 = 2131747452;
                        } else {
                            i2 = 2131747477;
                        }
                        arrayList.add(kh6.M0(i2, null));
                        if (D) {
                            i3 = 2131232276;
                        } else {
                            i3 = 2131232098;
                        }
                        arrayList3.add(Integer.valueOf(i3));
                    } else {
                        k10.s(null, 2131743135, arrayList, 2131232265, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = bm.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i4 = 0; i4 < size; i4++) {
                        iArr[i4] = ((Integer) arrayList3.get(i4)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                        @Override
                        public final void onClick(DialogInterface dialogInterface, int i5) {
                            e ga;
                            pa7 pa7Var2 = pa7Var;
                            boolean x4 = pa7Var2.x4();
                            e eVar = zc7.this;
                            boolean z = D;
                            long j = B0;
                            if (x4) {
                                if (z) {
                                    ga = ProfileActivity.a3(j);
                                } else {
                                    ga = kw1.ga(j);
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
                            bundle.putInt("message_id", pa7Var2.f1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new kw1(bundle));
                            }
                        }
                    };
                    de deVar = alertDialog$Builder.a;
                    deVar.Q = charSequenceArr;
                    deVar.R = iArr;
                    deVar.N = onClickListener;
                    zc7Var.showDialog(deVar);
                }
                return false;
            default:
                ux7 ux7Var = (ux7) obj;
                if (view instanceof tx7) {
                    tx7 tx7Var = (tx7) view;
                    ux7Var.c0(tx7Var.e);
                    tx7Var.performHapticFeedback(0);
                }
                return false;
        }
    }

    @Override
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                ((MediaSource) obj).lambda$dispose$2(j);
                return;
            default:
                MediaStream.j((MediaStream) obj, j);
                return;
        }
    }

    @Override
    public final void e(o27 o27Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                Bundle bundle = Bundle.EMPTY;
                o27Var.a(i, (hha) obj);
                return;
            default:
                o27Var.f(i, (ao8) obj);
                return;
        }
    }

    @Override
    public final void f(po8 po8Var, p27 p27Var) {
        ((uv2) this.b).accept(po8Var);
    }

    @Override
    public final void g(float f) {
        xs6 xs6Var = (xs6) this.b;
        snc sncVar = xs6Var.f1.b;
        if (sncVar.f != f) {
            sncVar.f = f;
            sncVar.c(false);
        }
        xs6Var.G0(xs6Var.d0);
    }

    @Override
    public final long get() {
        return ((so4) this.b).A();
    }

    @Override
    public final void h() {
        float f;
        kjb kjbVar = (kjb) this.b;
        TextView textView = kjbVar.O0;
        boolean a = kjbVar.d0.a();
        ImageView imageView = kjbVar.N0;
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
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        m18 m18Var;
        m18 m18Var2;
        int i2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 16:
                cjb cjbVar = (cjb) obj3;
                sgc sgcVar = (sgc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                int i3 = sgcVar.d;
                pgb pgbVar = (pgb) sgcVar.H;
                cjbVar.d(false, true);
                gkb gkbVar = cjbVar.P;
                if (pgbVar != gkbVar.L1 && !gkbVar.Y1) {
                    gkbVar.e1.setSelected(i3);
                    gkbVar.Y1 = true;
                    xh7 xh7Var = new xh7(gkbVar, i3, (byte) 27);
                    kjb kjbVar = gkbVar.w1;
                    pgb pgbVar2 = gkbVar.L1;
                    if (kjbVar != null && pgbVar2 != null) {
                        if (!kjbVar.l0()) {
                            xh7Var.run();
                            return;
                        }
                        pgbVar2.f();
                        Utilities.g.b(new zda(gkbVar, kjbVar, pgbVar2.i0, pgbVar2.j0, pgbVar2, kjbVar.o0.getPainting().E, kjbVar.l0(), xh7Var, (byte) 2));
                        return;
                    }
                    xh7Var.run();
                    return;
                }
                return;
            case 24:
                n18 n18Var = (n18) obj3;
                sgc sgcVar2 = (sgc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                float floatValue = ((Float) serializable).floatValue();
                Float f3 = (Float) serializable2;
                int i4 = sgcVar2.d;
                if (i4 == -1) {
                    boolean z = !n18Var.d;
                    n18Var.d = z;
                    ((ktb) view2).setChecked(z);
                    n18Var.a.h3.O(true);
                    n18Var.a0(true);
                    return;
                } else if (i4 == -2) {
                    ?? eVar = new e(null);
                    eVar.n = n18Var.n;
                    eVar.c = new u75(n18Var, view2, (byte) 16);
                    n18Var.presentFragment((e) eVar);
                    return;
                } else if (sgcVar2.a == 5 && i4 >= 0 && i4 < n18Var.f.length) {
                    if (!kh6.a0 ? floatValue >= view2.getMeasuredWidth() - bm.M(76.0f) : floatValue <= bm.M(76.0f)) {
                        if (n18Var.f[sgcVar2.d].isEmpty()) {
                            ((ow7) view2).setChecked(true);
                            n18Var.f[sgcVar2.d].add(new m18(0, 1439));
                            n18Var.Z(sgcVar2.d);
                        } else {
                            n18Var.f[sgcVar2.d].clear();
                            ((ow7) view2).setChecked(false);
                        }
                        ((ow7) view2).setValue(n18.d0(n18Var.f[sgcVar2.d]));
                        n18Var.a0(true);
                        return;
                    }
                    int i5 = (sgcVar2.d + 6) % 7;
                    int i6 = 0;
                    for (int i7 = 0; i7 < n18Var.f[i5].size(); i7++) {
                        if (((m18) n18Var.f[i5].get(i7)).b > i6) {
                            i6 = ((m18) n18Var.f[i5].get(i7)).b;
                        }
                    }
                    int max = Math.max(0, i6 - 1439);
                    int i8 = (sgcVar2.d + 1) % 7;
                    int i9 = 1440;
                    for (int i10 = 0; i10 < n18Var.f[i8].size(); i10++) {
                        if (((m18) n18Var.f[i8].get(i10)).a < i9) {
                            i9 = ((m18) n18Var.f[i8].get(i10)).a;
                        }
                    }
                    int i11 = i9 + 1439;
                    CharSequence charSequence = sgcVar2.m;
                    ArrayList arrayList = n18Var.f[sgcVar2.d];
                    int i12 = 0;
                    for (int i13 = 0; i13 < 7; i13++) {
                        ArrayList arrayList2 = n18Var.f[i13];
                        if (arrayList2 != null) {
                            i12 = Math.max(1, arrayList2.size()) + i12;
                        }
                    }
                    p18 p18Var = new p18(charSequence, arrayList, max, i11, 28 - i12);
                    p18Var.f = new o97(n18Var, (byte) 29);
                    p18Var.h = new sk7(n18Var, sgcVar2, (byte) 29);
                    n18Var.presentFragment(p18Var);
                    return;
                } else {
                    return;
                }
            default:
                final p18 p18Var2 = (p18) obj3;
                sgc sgcVar3 = (sgc) obj;
                final View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                int i14 = p18Var2.c;
                int i15 = p18Var2.d;
                ArrayList arrayList3 = p18Var2.b;
                int i16 = sgcVar3.d;
                if (i16 == -1) {
                    p18Var2.r = !p18Var2.r;
                    arrayList3.clear();
                    if (p18Var2.r) {
                        arrayList3.add(new m18(0, 1439));
                    }
                    ktb ktbVar = (ktb) view3;
                    boolean z2 = p18Var2.r;
                    sgcVar3.e = z2;
                    ktbVar.setChecked(z2);
                    boolean z3 = p18Var2.r;
                    if (z3) {
                        i2 = nwb.f6;
                    } else {
                        i2 = nwb.e6;
                    }
                    ktbVar.b(nwb.x0(null, i2, false), z3);
                    p18Var2.n.h3.O(true);
                    o97 o97Var = p18Var2.f;
                    if (o97Var != null) {
                        o97Var.run();
                        return;
                    }
                    return;
                } else if (i16 == -2) {
                    if (!arrayList3.isEmpty() && !p18Var2.Z()) {
                        int i17 = ((m18) k10.g(1, arrayList3)).b;
                        int j = Utilities.j(i17 + 30, i15 - 1, i14);
                        arrayList3.add(new m18(j, Utilities.j((i17 + 1560) / 2, i15, j + 1)));
                    } else {
                        if (p18Var2.Z()) {
                            arrayList3.clear();
                        }
                        int j2 = Utilities.j(480, i15 - 1, i14);
                        arrayList3.add(new m18(j2, Utilities.j(1200, i15, j2 + 1)));
                    }
                    o97 o97Var2 = p18Var2.f;
                    if (o97Var2 != null) {
                        o97Var2.run();
                    }
                    p18Var2.n.h3.O(true);
                    return;
                } else if (sgcVar3.a == 3 && (i = i16 / 3) >= 0 && i < arrayList3.size()) {
                    int i18 = i - 1;
                    if (i18 >= 0) {
                        m18Var = (m18) arrayList3.get(i18);
                    } else {
                        m18Var = null;
                    }
                    final m18 m18Var3 = (m18) arrayList3.get(i);
                    int i19 = i + 1;
                    if (i19 < arrayList3.size()) {
                        m18Var2 = (m18) arrayList3.get(i19);
                    } else {
                        m18Var2 = null;
                    }
                    int i20 = sgcVar3.d % 3;
                    if (i20 == 0) {
                        Activity parentActivity = p18Var2.getParentActivity();
                        String M0 = kh6.M0(2131752724, null);
                        int i21 = m18Var3.a;
                        if (m18Var != null) {
                            i14 = m18Var.b + 1;
                        }
                        dk.U(parentActivity, M0, i21, i14, m18Var3.b - 1, new glc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                m18 m18Var4 = m18Var3;
                                View view4 = view3;
                                p18 p18Var3 = p18Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean a0 = p18Var3.a0();
                                        int intValue = num4.intValue();
                                        m18Var4.a = intValue;
                                        ((gtb) view4).w(m18.a(intValue), true);
                                        if (a0 != p18Var3.a0()) {
                                            p18Var3.n.h3.O(true);
                                        }
                                        o97 o97Var3 = p18Var3.f;
                                        if (o97Var3 != null) {
                                            o97Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean a02 = p18Var3.a0();
                                        int intValue2 = num4.intValue();
                                        m18Var4.b = intValue2;
                                        ((gtb) view4).w(m18.a(intValue2), true);
                                        if (a02 != p18Var3.a0()) {
                                            p18Var3.n.h3.O(true);
                                        }
                                        o97 o97Var4 = p18Var3.f;
                                        if (o97Var4 != null) {
                                            o97Var4.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i20 == 1) {
                        Activity parentActivity2 = p18Var2.getParentActivity();
                        String M02 = kh6.M0(2131752730, null);
                        int i22 = m18Var3.b;
                        int i23 = m18Var3.a + 1;
                        if (m18Var2 != null) {
                            i15 = m18Var2.a - 1;
                        }
                        dk.U(parentActivity2, M02, i22, i23, i15, new glc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                m18 m18Var4 = m18Var3;
                                View view4 = view3;
                                p18 p18Var3 = p18Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean a0 = p18Var3.a0();
                                        int intValue = num4.intValue();
                                        m18Var4.a = intValue;
                                        ((gtb) view4).w(m18.a(intValue), true);
                                        if (a0 != p18Var3.a0()) {
                                            p18Var3.n.h3.O(true);
                                        }
                                        o97 o97Var3 = p18Var3.f;
                                        if (o97Var3 != null) {
                                            o97Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean a02 = p18Var3.a0();
                                        int intValue2 = num4.intValue();
                                        m18Var4.b = intValue2;
                                        ((gtb) view4).w(m18.a(intValue2), true);
                                        if (a02 != p18Var3.a0()) {
                                            p18Var3.n.h3.O(true);
                                        }
                                        o97 o97Var4 = p18Var3.f;
                                        if (o97Var4 != null) {
                                            o97Var4.run();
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
                            arrayList3.add(new m18(0, 1439));
                        }
                        p18Var2.n.h3.O(true);
                        o97 o97Var3 = p18Var2.f;
                        if (o97Var3 != null) {
                            o97Var3.run();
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
    public final Bitmap j(BitmapFactory.Options options) {
        hu6 hu6Var = (hu6) this.b;
        String str = hu6Var.i;
        if (str == null) {
            str = hu6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final void m(de deVar, int i) {
        vu9 vu9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ((ox7) obj).run();
                return;
            case 23:
                ux7 ux7Var = ((rx7) obj).b;
                SparseArray sparseArray = ux7Var.J;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    sx7 sx7Var = (sx7) sparseArray.valueAt(i2);
                    TLRPC.Document document = sx7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        tu9 tu9Var = ux7Var.getMediaDataController().A0;
                        TLRPC.Document document2 = sx7Var.e;
                        ArrayList arrayList2 = tu9Var.e;
                        if (document2 != null) {
                            if (!tu9Var.f) {
                                tu9Var.f(true);
                                tu9Var.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((su9) arrayList2.get(i3)).a != null && ((su9) arrayList2.get(i3)).a.id == document2.id) {
                                        arrayList2.remove(i3);
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    if (sx7Var.g != null && (vu9Var = (vu9) ux7Var.getMediaDataController().a0.get(sx7Var.g)) != null) {
                        vu9Var.c = true;
                        vu9Var.a();
                        int i4 = vu9Var.a;
                        hf4 H = hf4.H(i4);
                        String str = vu9Var.b;
                        H.b(str, false);
                        dy6.d0(i4).k1(str, null, true);
                    }
                    if (sx7Var == ux7Var.H) {
                        ux7Var.N = null;
                        ux7Var.H = (sx7) ux7Var.b.get(0);
                        ux7Var.I = true;
                    }
                    ux7Var.a.remove(sx7Var);
                    ux7Var.c.remove(sx7Var);
                }
                ux7Var.getMediaDataController().A0.h();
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
                    ux7Var.getConnectionsManager().sendRequest(saveringtone, new wg2((byte) 0));
                }
                ux7Var.d0();
                ux7Var.i0();
                ux7Var.e.f();
                deVar.dismiss();
                return;
            case 28:
                ((q48) obj).a.T1.p();
                return;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                bna.r = "";
                bna.w = false;
                bna.x();
                passcodeActivity.getMediaDataController().o();
                int childCount = passcodeActivity.c.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i6);
                        if (childAt instanceof evb) {
                            lxb.X(((evb) childAt).getTextView(), nwb.E6, null);
                        } else {
                            i6++;
                        }
                    }
                }
                dv7.e().k(53, new Object[0]);
                passcodeActivity.finishFragment();
                return;
        }
    }

    @Override
    public final Object n(q37 q37Var, p27 p27Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                e57 e57Var = (e57) obj;
                if (q37Var.i()) {
                    return qt5.b;
                }
                q37Var.t();
                e57Var.f(q37Var.t, p27Var);
                k57.W(q37Var, p27Var, i, new gia(0));
                return qt5.b;
            default:
                return q37Var.o(p27Var, cu5.u((yy6) obj), -1, -9223372036854775807L);
        }
    }

    @Override
    public final void p(int i) {
        mx7 mx7Var = (mx7) this.b;
        if (mx7Var.f == null && !mx7Var.h.e()) {
            mx7Var.n.c.c();
        }
        mx7Var.f();
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fp6 fp6Var = (fp6) obj;
                fp6Var.setScaleX(bm.U1(1.0f, 1.019f, f));
                fp6Var.setScaleY(bm.U1(1.0f, 1.019f, f));
                return;
            default:
                ((as6) obj).c0();
                return;
        }
    }

    public dp6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override
    public final void Y1(ArrayList arrayList) {
    }

    private final void a(float f, int i) {
    }

    private final void k(float f, int i) {
    }

    @Override
    public final void z0(int i, Drawable drawable) {
    }
}
