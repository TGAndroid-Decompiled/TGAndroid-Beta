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
public final class us6 implements qb4, vn4, eib, d47, ew2, u57, r57, NativeLifecycleLock.NativeDisposer, uf9, bk, gp7, lr6, xmc, yt5, p4a, vd, hjc, wd1, ez4 {
    public final byte a;
    public final Object b;

    public us6(nia niaVar) {
        this.a = (byte) 3;
        Bundle bundle = Bundle.EMPTY;
        this.b = niaVar;
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        pd7 pd7Var = (pd7) this.b;
        if (z) {
            long j = i;
            if (pd7Var.s1 != j) {
                pd7Var.s1 = j;
                pd7Var.m1.setText(pd7.A0(j));
            }
            pd7Var.z0(true);
        }
    }

    @Override
    public final uo6 S0() {
        return null;
    }

    @Override
    public final boolean T1(int i) {
        return true;
    }

    @Override
    public final void accept(Object obj) {
        ((jp8) obj).b((jo8) this.b);
    }

    @Override
    public final void b(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override
    public final boolean c(int i, View view) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                final md7 md7Var = (md7) obj;
                if (i >= md7Var.J && i < md7Var.K) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final bb7 bb7Var = (bb7) md7Var.y.get(i - md7Var.J);
                    final long B0 = bb7.B0(bb7Var.k);
                    final boolean D = si3.D(B0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, md7Var.getResourceProvider(), md7Var.getParentActivity());
                    if (bb7Var.y4()) {
                        if (D) {
                            i2 = 2131747428;
                        } else {
                            i2 = 2131747453;
                        }
                        arrayList.add(ii6.M0(i2, null));
                        if (D) {
                            i3 = 2131232276;
                        } else {
                            i3 = 2131232098;
                        }
                        arrayList3.add(Integer.valueOf(i3));
                    } else {
                        o40.t(null, 2131743105, arrayList, 2131232265, arrayList3);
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
                            e da;
                            bb7 bb7Var2 = bb7Var;
                            boolean y4 = bb7Var2.y4();
                            e eVar = md7.this;
                            boolean z = D;
                            long j = B0;
                            if (y4) {
                                if (z) {
                                    da = ProfileActivity.b3(j);
                                } else {
                                    da = gw1.da(j);
                                }
                                eVar.presentFragment(da);
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (z) {
                                bundle.putLong("user_id", j);
                            } else {
                                bundle.putLong("chat_id", -j);
                            }
                            bundle.putInt("message_id", bb7Var2.f1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new gw1(bundle));
                            }
                        }
                    };
                    de deVar = alertDialog$Builder.a;
                    deVar.Q = charSequenceArr;
                    deVar.R = iArr;
                    deVar.N = onClickListener;
                    md7Var.showDialog(deVar);
                }
                return false;
            default:
                iy7 iy7Var = (iy7) obj;
                if (view instanceof hy7) {
                    hy7 hy7Var = (hy7) view;
                    iy7Var.d0(hy7Var.e);
                    hy7Var.performHapticFeedback(0);
                }
                return false;
        }
    }

    @Override
    public final void d(a37 a37Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                Bundle bundle = Bundle.EMPTY;
                a37Var.a(i, (nia) obj);
                return;
            default:
                a37Var.f(i, (uo8) obj);
                return;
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
    public final Object e(Object obj, Object obj2) {
        return a4f.b((List) ((Collection) obj2), new hr6(((tp7) this.b).f, obj));
    }

    @Override
    public final void f(jp8 jp8Var, b37 b37Var) {
        ((ew2) this.b).accept(jp8Var);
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
    public final long get() {
        return ((yl4) this.b).D();
    }

    @Override
    public final void h(float f) {
        ut6 ut6Var = (ut6) this.b;
        kpc kpcVar = ut6Var.f1.b;
        if (kpcVar.f != f) {
            kpcVar.f = f;
            kpcVar.c(false);
        }
        ut6Var.G0(ut6Var.d0);
    }

    @Override
    public final void i() {
        float f;
        blb blbVar = (blb) this.b;
        TextView textView = blbVar.P0;
        boolean a = blbVar.e0.a();
        ImageView imageView = blbVar.O0;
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
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        i28 i28Var;
        i28 i28Var2;
        int i2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 15:
                tkb tkbVar = (tkb) obj3;
                iic iicVar = (iic) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                int i3 = iicVar.d;
                gib gibVar = (gib) iicVar.H;
                tkbVar.d(false, true);
                xlb xlbVar = tkbVar.P;
                if (gibVar != xlbVar.L1 && !xlbVar.Y1) {
                    xlbVar.e1.setSelected(i3);
                    xlbVar.Y1 = true;
                    ki7 ki7Var = new ki7(xlbVar, i3, (byte) 27);
                    blb blbVar = xlbVar.w1;
                    gib gibVar2 = xlbVar.L1;
                    if (blbVar != null && gibVar2 != null) {
                        if (!blbVar.l0()) {
                            ki7Var.run();
                            return;
                        }
                        gibVar2.f();
                        Utilities.g.b(new bfa(xlbVar, blbVar, gibVar2.i0, gibVar2.j0, gibVar2, blbVar.p0.getPainting().E, blbVar.l0(), ki7Var, (byte) 2));
                        return;
                    }
                    ki7Var.run();
                    return;
                }
                return;
            case 23:
                j28 j28Var = (j28) obj3;
                iic iicVar2 = (iic) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                float floatValue = ((Float) serializable).floatValue();
                Float f3 = (Float) serializable2;
                int i4 = iicVar2.d;
                if (i4 == -1) {
                    boolean z = !j28Var.d;
                    j28Var.d = z;
                    ((cvb) view2).setChecked(z);
                    j28Var.a.h3.O(true);
                    j28Var.b0(true);
                    return;
                } else if (i4 == -2) {
                    ?? eVar = new e(null);
                    eVar.n = j28Var.n;
                    eVar.c = new m85(j28Var, view2, (byte) 17);
                    j28Var.presentFragment((e) eVar);
                    return;
                } else if (iicVar2.a == 5 && i4 >= 0 && i4 < j28Var.f.length) {
                    if (!ii6.a0 ? floatValue >= view2.getMeasuredWidth() - bm.M(76.0f) : floatValue <= bm.M(76.0f)) {
                        if (j28Var.f[iicVar2.d].isEmpty()) {
                            ((dx7) view2).setChecked(true);
                            j28Var.f[iicVar2.d].add(new i28(0, 1439));
                            j28Var.a0(iicVar2.d);
                        } else {
                            j28Var.f[iicVar2.d].clear();
                            ((dx7) view2).setChecked(false);
                        }
                        ((dx7) view2).setValue(j28.e0(j28Var.f[iicVar2.d]));
                        j28Var.b0(true);
                        return;
                    }
                    int i5 = (iicVar2.d + 6) % 7;
                    int i6 = 0;
                    for (int i7 = 0; i7 < j28Var.f[i5].size(); i7++) {
                        if (((i28) j28Var.f[i5].get(i7)).b > i6) {
                            i6 = ((i28) j28Var.f[i5].get(i7)).b;
                        }
                    }
                    int max = Math.max(0, i6 - 1439);
                    int i8 = (iicVar2.d + 1) % 7;
                    int i9 = 1440;
                    for (int i10 = 0; i10 < j28Var.f[i8].size(); i10++) {
                        if (((i28) j28Var.f[i8].get(i10)).a < i9) {
                            i9 = ((i28) j28Var.f[i8].get(i10)).a;
                        }
                    }
                    int i11 = i9 + 1439;
                    CharSequence charSequence = iicVar2.m;
                    ArrayList arrayList = j28Var.f[iicVar2.d];
                    int i12 = 0;
                    for (int i13 = 0; i13 < 7; i13++) {
                        ArrayList arrayList2 = j28Var.f[i13];
                        if (arrayList2 != null) {
                            i12 += Math.max(1, arrayList2.size());
                        }
                    }
                    l28 l28Var = new l28(charSequence, arrayList, max, i11, 28 - i12);
                    l28Var.f = new da7(j28Var, (byte) 29);
                    l28Var.h = new h28(j28Var, iicVar2, (byte) 0);
                    j28Var.presentFragment(l28Var);
                    return;
                } else {
                    return;
                }
            default:
                final l28 l28Var2 = (l28) obj3;
                iic iicVar3 = (iic) obj;
                final View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                int i14 = l28Var2.c;
                int i15 = l28Var2.d;
                ArrayList arrayList3 = l28Var2.b;
                int i16 = iicVar3.d;
                if (i16 == -1) {
                    l28Var2.r = !l28Var2.r;
                    arrayList3.clear();
                    if (l28Var2.r) {
                        arrayList3.add(new i28(0, 1439));
                    }
                    cvb cvbVar = (cvb) view3;
                    boolean z2 = l28Var2.r;
                    iicVar3.e = z2;
                    cvbVar.setChecked(z2);
                    boolean z3 = l28Var2.r;
                    if (z3) {
                        i2 = eyb.Z5;
                    } else {
                        i2 = eyb.Y5;
                    }
                    cvbVar.b(eyb.v0(null, i2, false), z3);
                    l28Var2.n.h3.O(true);
                    da7 da7Var = l28Var2.f;
                    if (da7Var != null) {
                        da7Var.run();
                        return;
                    }
                    return;
                } else if (i16 == -2) {
                    if (!arrayList3.isEmpty() && !l28Var2.a0()) {
                        int i17 = ((i28) o40.h(1, arrayList3)).b;
                        int j = Utilities.j(i17 + 30, i15 - 1, i14);
                        arrayList3.add(new i28(j, Utilities.j((i17 + 1560) / 2, i15, j + 1)));
                    } else {
                        if (l28Var2.a0()) {
                            arrayList3.clear();
                        }
                        int j2 = Utilities.j(480, i15 - 1, i14);
                        arrayList3.add(new i28(j2, Utilities.j(1200, i15, j2 + 1)));
                    }
                    da7 da7Var2 = l28Var2.f;
                    if (da7Var2 != null) {
                        da7Var2.run();
                    }
                    l28Var2.n.h3.O(true);
                    return;
                } else if (iicVar3.a == 3 && (i = i16 / 3) >= 0 && i < arrayList3.size()) {
                    int i18 = i - 1;
                    if (i18 >= 0) {
                        i28Var = (i28) arrayList3.get(i18);
                    } else {
                        i28Var = null;
                    }
                    final i28 i28Var3 = (i28) arrayList3.get(i);
                    int i19 = i + 1;
                    if (i19 < arrayList3.size()) {
                        i28Var2 = (i28) arrayList3.get(i19);
                    } else {
                        i28Var2 = null;
                    }
                    int i20 = iicVar3.d % 3;
                    if (i20 == 0) {
                        Activity parentActivity = l28Var2.getParentActivity();
                        String M0 = ii6.M0(2131752725, null);
                        int i21 = i28Var3.a;
                        if (i28Var != null) {
                            i14 = i28Var.b + 1;
                        }
                        dk.U(parentActivity, M0, i21, i14, i28Var3.b - 1, new zmc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                i28 i28Var4 = i28Var3;
                                View view4 = view3;
                                l28 l28Var3 = l28Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean b0 = l28Var3.b0();
                                        int intValue = num4.intValue();
                                        i28Var4.a = intValue;
                                        ((yub) view4).w(i28.a(intValue), true);
                                        if (b0 != l28Var3.b0()) {
                                            l28Var3.n.h3.O(true);
                                        }
                                        da7 da7Var3 = l28Var3.f;
                                        if (da7Var3 != null) {
                                            da7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean b02 = l28Var3.b0();
                                        int intValue2 = num4.intValue();
                                        i28Var4.b = intValue2;
                                        ((yub) view4).w(i28.a(intValue2), true);
                                        if (b02 != l28Var3.b0()) {
                                            l28Var3.n.h3.O(true);
                                        }
                                        da7 da7Var4 = l28Var3.f;
                                        if (da7Var4 != null) {
                                            da7Var4.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i20 == 1) {
                        Activity parentActivity2 = l28Var2.getParentActivity();
                        String M02 = ii6.M0(2131752731, null);
                        int i22 = i28Var3.b;
                        int i23 = i28Var3.a + 1;
                        if (i28Var2 != null) {
                            i15 = i28Var2.a - 1;
                        }
                        dk.U(parentActivity2, M02, i22, i23, i15, new zmc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                i28 i28Var4 = i28Var3;
                                View view4 = view3;
                                l28 l28Var3 = l28Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean b0 = l28Var3.b0();
                                        int intValue = num4.intValue();
                                        i28Var4.a = intValue;
                                        ((yub) view4).w(i28.a(intValue), true);
                                        if (b0 != l28Var3.b0()) {
                                            l28Var3.n.h3.O(true);
                                        }
                                        da7 da7Var3 = l28Var3.f;
                                        if (da7Var3 != null) {
                                            da7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean b02 = l28Var3.b0();
                                        int intValue2 = num4.intValue();
                                        i28Var4.b = intValue2;
                                        ((yub) view4).w(i28.a(intValue2), true);
                                        if (b02 != l28Var3.b0()) {
                                            l28Var3.n.h3.O(true);
                                        }
                                        da7 da7Var4 = l28Var3.f;
                                        if (da7Var4 != null) {
                                            da7Var4.run();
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
                            arrayList3.add(new i28(0, 1439));
                        }
                        l28Var2.n.h3.O(true);
                        da7 da7Var3 = l28Var2.f;
                        if (da7Var3 != null) {
                            da7Var3.run();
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
    public final Object k(e47 e47Var, b37 b37Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                r57 r57Var = (r57) obj;
                if (e47Var.i()) {
                    return nu5.b;
                }
                e47Var.t();
                r57Var.f(e47Var.t, b37Var);
                x57.W(e47Var, b37Var, i, new nja(0));
                return nu5.b;
            default:
                return e47Var.o(b37Var, zu5.u((lz6) obj), -1, -9223372036854775807L);
        }
    }

    @Override
    public final Object n(Object obj) {
        yn7 yn7Var = (yn7) obj;
        return Float.valueOf(((vo4) this.b).a / 100.0f);
    }

    @Override
    public final void o(de deVar, int i) {
        wv9 wv9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 20:
                ((cy7) obj).run();
                return;
            case 22:
                iy7 iy7Var = ((fy7) obj).b;
                SparseArray sparseArray = iy7Var.J;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    gy7 gy7Var = (gy7) sparseArray.valueAt(i2);
                    TLRPC.Document document = gy7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        uv9 uv9Var = iy7Var.getMediaDataController().A0;
                        TLRPC.Document document2 = gy7Var.e;
                        ArrayList arrayList2 = uv9Var.e;
                        if (document2 != null) {
                            if (!uv9Var.f) {
                                uv9Var.f(true);
                                uv9Var.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((tv9) arrayList2.get(i3)).a != null && ((tv9) arrayList2.get(i3)).a.id == document2.id) {
                                        arrayList2.remove(i3);
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    if (gy7Var.g != null && (wv9Var = (wv9) iy7Var.getMediaDataController().a0.get(gy7Var.g)) != null) {
                        wv9Var.c = true;
                        wv9Var.a();
                        int i4 = wv9Var.a;
                        xf4 H = xf4.H(i4);
                        String str = wv9Var.b;
                        H.b(str, false);
                        qy6.d0(i4).k1(str, null, true);
                    }
                    if (gy7Var == iy7Var.H) {
                        iy7Var.N = null;
                        iy7Var.H = (gy7) iy7Var.b.get(0);
                        iy7Var.I = true;
                    }
                    iy7Var.a.remove(gy7Var);
                    iy7Var.c.remove(gy7Var);
                }
                iy7Var.getMediaDataController().A0.h();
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
                    iy7Var.getConnectionsManager().sendRequest(saveringtone, new eh2((byte) 0));
                }
                iy7Var.e0();
                iy7Var.j0();
                iy7Var.e.f();
                deVar.dismiss();
                return;
            case 27:
                ((l58) obj).a.U1.p();
                return;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                hoa.r = "";
                hoa.w = false;
                hoa.x();
                passcodeActivity.getMediaDataController().o();
                int childCount = passcodeActivity.c.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i6);
                        if (childAt instanceof wwb) {
                            gzb.X(((wwb) childAt).getTextView(), eyb.y6, null);
                        } else {
                            i6++;
                        }
                    }
                }
                sv7.e().k(53, new Object[0]);
                passcodeActivity.finishFragment();
                return;
        }
    }

    @Override
    public final void s(int i) {
        ay7 ay7Var = (ay7) this.b;
        if (ay7Var.f == null && !ay7Var.h.e()) {
            ay7Var.n.c.c();
        }
        ay7Var.f();
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (z && !TextUtils.isEmpty(musicPlayerService.n)) {
            bb7 bb7Var = MediaController.y().v0;
            if (bb7Var != null) {
                musicPlayerService.a(bb7Var, true);
            }
            musicPlayerService.n = null;
        }
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        ((xs6) this.b).d0();
    }

    @Override
    public final uo6 u1() {
        return null;
    }

    public us6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void l2(ArrayList arrayList) {
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override
    public final void E(float f, int i) {
    }

    @Override
    public final void x(int i, Drawable drawable) {
    }
}
