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
public final class cp6 implements za4, en4, igb, d37, sv2, v47, s47, NativeLifecycleLock.NativeDisposer, oe9, ak, go7, oq6, vkc, at5, f3a, ud, fhc, td1 {
    public final byte a;
    public final Object b;

    public cp6(zga zgaVar) {
        this.a = (byte) 4;
        Bundle bundle = Bundle.EMPTY;
        this.b = zgaVar;
    }

    @Override
    public final boolean A1(int i) {
        return true;
    }

    @Override
    public final vn6 D0() {
        return null;
    }

    @Override
    public final void I(float f, int i) {
        byte b = this.a;
    }

    @Override
    public final vn6 W0() {
        return null;
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
        boolean z4 = MusicPlayerService.s;
        if (z && !TextUtils.isEmpty(musicPlayerService.n)) {
            ca7 ca7Var = MediaController.y().v0;
            if (ca7Var != null) {
                musicPlayerService.a(ca7Var, true);
            }
            musicPlayerService.n = null;
        }
    }

    @Override
    public final void accept(Object obj) {
        ((fo8) obj).c((fn8) this.b);
    }

    @Override
    public final void b(Canvas canvas) {
        ((Layout) this.b).draw(canvas);
    }

    @Override
    public final Object c(Object obj, Object obj2) {
        return q1f.b((List) ((Collection) obj2), new kq6(((to7) this.b).f, obj));
    }

    @Override
    public final boolean d(int i, View view) {
        int i2;
        int i3;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                final nc7 nc7Var = (nc7) obj;
                if (i >= nc7Var.J && i < nc7Var.K) {
                    try {
                        view.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final ca7 ca7Var = (ca7) nc7Var.y.get(i - nc7Var.J);
                    final long B0 = ca7.B0(ca7Var.k);
                    final boolean D = fi3.D(B0);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nc7Var.getResourceProvider(), nc7Var.getParentActivity());
                    if (ca7Var.x4()) {
                        if (D) {
                            i2 = 2131747444;
                        } else {
                            i2 = 2131747469;
                        }
                        arrayList.add(jh6.M0(i2, null));
                        if (D) {
                            i3 = 2131232276;
                        } else {
                            i3 = 2131232098;
                        }
                        arrayList3.add(Integer.valueOf(i3));
                    } else {
                        j10.s(null, 2131743121, arrayList, 2131232265, arrayList3);
                    }
                    arrayList2.add(0);
                    CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[arrayList2.size()]);
                    Typeface typeface = am.a;
                    int size = arrayList3.size();
                    int[] iArr = new int[size];
                    for (int i4 = 0; i4 < size; i4++) {
                        iArr[i4] = ((Integer) arrayList3.get(i4)).intValue();
                    }
                    DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
                        @Override
                        public final void onClick(DialogInterface dialogInterface, int i5) {
                            e ha;
                            ca7 ca7Var2 = ca7Var;
                            boolean x4 = ca7Var2.x4();
                            e eVar = nc7.this;
                            boolean z = D;
                            long j = B0;
                            if (x4) {
                                if (z) {
                                    ha = ProfileActivity.b3(j);
                                } else {
                                    ha = hw1.ha(j);
                                }
                                eVar.presentFragment(ha);
                                return;
                            }
                            Bundle bundle = new Bundle();
                            if (z) {
                                bundle.putLong("user_id", j);
                            } else {
                                bundle.putLong("chat_id", -j);
                            }
                            bundle.putInt("message_id", ca7Var2.f1());
                            bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                            if (eVar.getMessagesController().C(bundle, eVar, null, null)) {
                                eVar.presentFragment(new hw1(bundle));
                            }
                        }
                    };
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.Q = charSequenceArr;
                    ceVar.R = iArr;
                    ceVar.N = onClickListener;
                    nc7Var.showDialog(ceVar);
                }
                return false;
            default:
                hx7 hx7Var = (hx7) obj;
                if (view instanceof gx7) {
                    gx7 gx7Var = (gx7) view;
                    hx7Var.d0(gx7Var.e);
                    gx7Var.performHapticFeedback(0);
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
    public final void e(c27 c27Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                Bundle bundle = Bundle.EMPTY;
                c27Var.a(i, (zga) obj);
                return;
            default:
                c27Var.f(i, (qn8) obj);
                return;
        }
    }

    @Override
    public final void f(fo8 fo8Var, d27 d27Var) {
        ((sv2) this.b).accept(fo8Var);
    }

    @Override
    public final void g(float f) {
        ws6 ws6Var = (ws6) this.b;
        hnc hncVar = ws6Var.f1.b;
        if (hncVar.f != f) {
            hncVar.f = f;
            hncVar.c(false);
        }
        ws6Var.G0(ws6Var.d0);
    }

    @Override
    public final long get() {
        return ((fj4) this.b).D();
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        int i;
        b18 b18Var;
        b18 b18Var2;
        int i2;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 16:
                xib xibVar = (xib) obj3;
                ggc ggcVar = (ggc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                int i3 = ggcVar.d;
                kgb kgbVar = (kgb) ggcVar.H;
                xibVar.d(false, true);
                bkb bkbVar = xibVar.P;
                if (kgbVar != bkbVar.L1 && !bkbVar.Y1) {
                    bkbVar.e1.setSelected(i3);
                    bkbVar.Y1 = true;
                    jh7 jh7Var = new jh7(bkbVar, i3, (byte) 27);
                    fjb fjbVar = bkbVar.w1;
                    kgb kgbVar2 = bkbVar.L1;
                    if (fjbVar != null && kgbVar2 != null) {
                        if (!fjbVar.l0()) {
                            jh7Var.run();
                            return;
                        }
                        kgbVar2.f();
                        Utilities.g.b(new sda(bkbVar, fjbVar, kgbVar2.i0, kgbVar2.j0, kgbVar2, fjbVar.o0.getPainting().E, fjbVar.l0(), jh7Var, (byte) 2));
                        return;
                    }
                    jh7Var.run();
                    return;
                }
                return;
            case 24:
                c18 c18Var = (c18) obj3;
                ggc ggcVar2 = (ggc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                float floatValue = ((Float) serializable).floatValue();
                Float f3 = (Float) serializable2;
                int i4 = ggcVar2.d;
                if (i4 == -1) {
                    boolean z = !c18Var.d;
                    c18Var.d = z;
                    ((ftb) view2).setChecked(z);
                    c18Var.a.h3.O(true);
                    c18Var.b0(true);
                    return;
                } else if (i4 == -2) {
                    ?? eVar = new e(null);
                    eVar.n = c18Var.n;
                    eVar.c = new t75(c18Var, view2, (byte) 17);
                    c18Var.presentFragment((e) eVar);
                    return;
                } else if (ggcVar2.a == 5 && i4 >= 0 && i4 < c18Var.f.length) {
                    if (!jh6.a0 ? floatValue >= view2.getMeasuredWidth() - am.M(76.0f) : floatValue <= am.M(76.0f)) {
                        if (c18Var.f[ggcVar2.d].isEmpty()) {
                            ((cw7) view2).setChecked(true);
                            c18Var.f[ggcVar2.d].add(new b18(0, 1439));
                            c18Var.a0(ggcVar2.d);
                        } else {
                            c18Var.f[ggcVar2.d].clear();
                            ((cw7) view2).setChecked(false);
                        }
                        ((cw7) view2).setValue(c18.e0(c18Var.f[ggcVar2.d]));
                        c18Var.b0(true);
                        return;
                    }
                    int i5 = (ggcVar2.d + 6) % 7;
                    int i6 = 0;
                    for (int i7 = 0; i7 < c18Var.f[i5].size(); i7++) {
                        if (((b18) c18Var.f[i5].get(i7)).b > i6) {
                            i6 = ((b18) c18Var.f[i5].get(i7)).b;
                        }
                    }
                    int max = Math.max(0, i6 - 1439);
                    int i8 = (ggcVar2.d + 1) % 7;
                    int i9 = 1440;
                    for (int i10 = 0; i10 < c18Var.f[i8].size(); i10++) {
                        if (((b18) c18Var.f[i8].get(i10)).a < i9) {
                            i9 = ((b18) c18Var.f[i8].get(i10)).a;
                        }
                    }
                    int i11 = i9 + 1439;
                    CharSequence charSequence = ggcVar2.m;
                    ArrayList arrayList = c18Var.f[ggcVar2.d];
                    int i12 = 0;
                    for (int i13 = 0; i13 < 7; i13++) {
                        ArrayList arrayList2 = c18Var.f[i13];
                        if (arrayList2 != null) {
                            i12 = Math.max(1, arrayList2.size()) + i12;
                        }
                    }
                    e18 e18Var = new e18(charSequence, arrayList, max, i11, 28 - i12);
                    e18Var.f = new qa7(c18Var, (byte) 27);
                    e18Var.h = new fk7(c18Var, ggcVar2, (byte) 29);
                    c18Var.presentFragment(e18Var);
                    return;
                } else {
                    return;
                }
            default:
                final e18 e18Var2 = (e18) obj3;
                ggc ggcVar3 = (ggc) obj;
                final View view3 = (View) obj2;
                Integer num3 = (Integer) number;
                Float f4 = (Float) serializable;
                Float f5 = (Float) serializable2;
                int i14 = e18Var2.c;
                int i15 = e18Var2.d;
                ArrayList arrayList3 = e18Var2.b;
                int i16 = ggcVar3.d;
                if (i16 == -1) {
                    e18Var2.r = !e18Var2.r;
                    arrayList3.clear();
                    if (e18Var2.r) {
                        arrayList3.add(new b18(0, 1439));
                    }
                    ftb ftbVar = (ftb) view3;
                    boolean z2 = e18Var2.r;
                    ggcVar3.e = z2;
                    ftbVar.setChecked(z2);
                    boolean z3 = e18Var2.r;
                    if (z3) {
                        i2 = jwb.f6;
                    } else {
                        i2 = jwb.e6;
                    }
                    ftbVar.b(jwb.x0(null, i2, false), z3);
                    e18Var2.n.h3.O(true);
                    qa7 qa7Var = e18Var2.f;
                    if (qa7Var != null) {
                        qa7Var.run();
                        return;
                    }
                    return;
                } else if (i16 == -2) {
                    if (!arrayList3.isEmpty() && !e18Var2.a0()) {
                        int i17 = ((b18) j10.g(1, arrayList3)).b;
                        int j = Utilities.j(i17 + 30, i15 - 1, i14);
                        arrayList3.add(new b18(j, Utilities.j((i17 + 1560) / 2, i15, j + 1)));
                    } else {
                        if (e18Var2.a0()) {
                            arrayList3.clear();
                        }
                        int j2 = Utilities.j(480, i15 - 1, i14);
                        arrayList3.add(new b18(j2, Utilities.j(1200, i15, j2 + 1)));
                    }
                    qa7 qa7Var2 = e18Var2.f;
                    if (qa7Var2 != null) {
                        qa7Var2.run();
                    }
                    e18Var2.n.h3.O(true);
                    return;
                } else if (ggcVar3.a == 3 && (i = i16 / 3) >= 0 && i < arrayList3.size()) {
                    int i18 = i - 1;
                    if (i18 >= 0) {
                        b18Var = (b18) arrayList3.get(i18);
                    } else {
                        b18Var = null;
                    }
                    final b18 b18Var3 = (b18) arrayList3.get(i);
                    int i19 = i + 1;
                    if (i19 < arrayList3.size()) {
                        b18Var2 = (b18) arrayList3.get(i19);
                    } else {
                        b18Var2 = null;
                    }
                    int i20 = ggcVar3.d % 3;
                    if (i20 == 0) {
                        Activity parentActivity = e18Var2.getParentActivity();
                        String M0 = jh6.M0(2131752725, null);
                        int i21 = b18Var3.a;
                        if (b18Var != null) {
                            i14 = b18Var.b + 1;
                        }
                        ck.U(parentActivity, M0, i21, i14, b18Var3.b - 1, new xkc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                b18 b18Var4 = b18Var3;
                                View view4 = view3;
                                e18 e18Var3 = e18Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean b0 = e18Var3.b0();
                                        int intValue = num4.intValue();
                                        b18Var4.a = intValue;
                                        ((btb) view4).w(b18.a(intValue), true);
                                        if (b0 != e18Var3.b0()) {
                                            e18Var3.n.h3.O(true);
                                        }
                                        qa7 qa7Var3 = e18Var3.f;
                                        if (qa7Var3 != null) {
                                            qa7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean b02 = e18Var3.b0();
                                        int intValue2 = num4.intValue();
                                        b18Var4.b = intValue2;
                                        ((btb) view4).w(b18.a(intValue2), true);
                                        if (b02 != e18Var3.b0()) {
                                            e18Var3.n.h3.O(true);
                                        }
                                        qa7 qa7Var4 = e18Var3.f;
                                        if (qa7Var4 != null) {
                                            qa7Var4.run();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    } else if (i20 == 1) {
                        Activity parentActivity2 = e18Var2.getParentActivity();
                        String M02 = jh6.M0(2131752731, null);
                        int i22 = b18Var3.b;
                        int i23 = b18Var3.a + 1;
                        if (b18Var2 != null) {
                            i15 = b18Var2.a - 1;
                        }
                        ck.U(parentActivity2, M02, i22, i23, i15, new xkc() {
                            @Override
                            public final void a(Object obj4) {
                                byte b2 = r4;
                                b18 b18Var4 = b18Var3;
                                View view4 = view3;
                                e18 e18Var3 = e18Var2;
                                Integer num4 = (Integer) obj4;
                                switch (b2) {
                                    case 0:
                                        boolean b0 = e18Var3.b0();
                                        int intValue = num4.intValue();
                                        b18Var4.a = intValue;
                                        ((btb) view4).w(b18.a(intValue), true);
                                        if (b0 != e18Var3.b0()) {
                                            e18Var3.n.h3.O(true);
                                        }
                                        qa7 qa7Var3 = e18Var3.f;
                                        if (qa7Var3 != null) {
                                            qa7Var3.run();
                                            return;
                                        }
                                        return;
                                    default:
                                        boolean b02 = e18Var3.b0();
                                        int intValue2 = num4.intValue();
                                        b18Var4.b = intValue2;
                                        ((btb) view4).w(b18.a(intValue2), true);
                                        if (b02 != e18Var3.b0()) {
                                            e18Var3.n.h3.O(true);
                                        }
                                        qa7 qa7Var4 = e18Var3.f;
                                        if (qa7Var4 != null) {
                                            qa7Var4.run();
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
                            arrayList3.add(new b18(0, 1439));
                        }
                        e18Var2.n.h3.O(true);
                        qa7 qa7Var3 = e18Var2.f;
                        if (qa7Var3 != null) {
                            qa7Var3.run();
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
    public final void j() {
        float f;
        fjb fjbVar = (fjb) this.b;
        TextView textView = fjbVar.O0;
        boolean a = fjbVar.d0.a();
        ImageView imageView = fjbVar.N0;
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
    public final Bitmap k(BitmapFactory.Options options) {
        vt6 vt6Var = (vt6) this.b;
        String str = vt6Var.i;
        if (str == null) {
            str = vt6Var.I;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    @Override
    public final Object n(e37 e37Var, d27 d27Var, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                s47 s47Var = (s47) obj;
                if (e37Var.i()) {
                    return pt5.b;
                }
                e37Var.t();
                s47Var.f(e37Var.t, d27Var);
                y47.W(e37Var, d27Var, i, new yha(0));
                return pt5.b;
            default:
                return e37Var.o(d27Var, bu5.u((my6) obj), -1, -9223372036854775807L);
        }
    }

    @Override
    public final void o(int i) {
        zw7 zw7Var = (zw7) this.b;
        if (zw7Var.f == null && !zw7Var.h.e()) {
            zw7Var.n.c.c();
        }
        zw7Var.f();
    }

    @Override
    public final void p(ce ceVar, int i) {
        mu9 mu9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ((bx7) obj).run();
                return;
            case 23:
                hx7 hx7Var = ((ex7) obj).b;
                SparseArray sparseArray = hx7Var.J;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    fx7 fx7Var = (fx7) sparseArray.valueAt(i2);
                    TLRPC.Document document = fx7Var.e;
                    if (document != null) {
                        arrayList.add(document);
                        ku9 ku9Var = hx7Var.getMediaDataController().A0;
                        TLRPC.Document document2 = fx7Var.e;
                        ArrayList arrayList2 = ku9Var.e;
                        if (document2 != null) {
                            if (!ku9Var.f) {
                                ku9Var.f(true);
                                ku9Var.f = true;
                            }
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList2.size()) {
                                    if (((ju9) arrayList2.get(i3)).a != null && ((ju9) arrayList2.get(i3)).a.id == document2.id) {
                                        arrayList2.remove(i3);
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    if (fx7Var.g != null && (mu9Var = (mu9) hx7Var.getMediaDataController().a0.get(fx7Var.g)) != null) {
                        mu9Var.c = true;
                        mu9Var.a();
                        int i4 = mu9Var.a;
                        gf4 H = gf4.H(i4);
                        String str = mu9Var.b;
                        H.b(str, false);
                        rx6.d0(i4).k1(str, null, true);
                    }
                    if (fx7Var == hx7Var.H) {
                        hx7Var.N = null;
                        hx7Var.H = (fx7) hx7Var.b.get(0);
                        hx7Var.I = true;
                    }
                    hx7Var.a.remove(fx7Var);
                    hx7Var.c.remove(fx7Var);
                }
                hx7Var.getMediaDataController().A0.h();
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
                    hx7Var.getConnectionsManager().sendRequest(saveringtone, new vg2((byte) 0));
                }
                hx7Var.e0();
                hx7Var.j0();
                hx7Var.e.f();
                ceVar.dismiss();
                return;
            case 28:
                ((e48) obj).a.T1.p();
                return;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.getClass();
                uma.r = "";
                uma.w = false;
                uma.x();
                passcodeActivity.getMediaDataController().o();
                int childCount = passcodeActivity.c.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 < childCount) {
                        View childAt = passcodeActivity.c.getChildAt(i6);
                        if (childAt instanceof avb) {
                            hxb.X(((avb) childAt).getTextView(), jwb.E6, null);
                        } else {
                            i6++;
                        }
                    }
                }
                ru7.e().k(53, new Object[0]);
                passcodeActivity.finishFragment();
                return;
        }
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ep6 ep6Var = (ep6) obj;
                ep6Var.setScaleX(am.U1(1.0f, 1.019f, f));
                ep6Var.setScaleY(am.U1(1.0f, 1.019f, f));
                return;
            default:
                ((zr6) obj).d0();
                return;
        }
    }

    @Override
    public final void s(int i, int i2, boolean z) {
        oc7 oc7Var = (oc7) this.b;
        if (z) {
            long j = i;
            if (oc7Var.s1 != j) {
                oc7Var.s1 = j;
                oc7Var.m1.setText(oc7.A0(j));
            }
            oc7Var.z0(true);
        }
    }

    public cp6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }

    private final void a(float f, int i) {
    }

    private final void h(float f, int i) {
    }

    @Override
    public final void y0(int i, Drawable drawable) {
    }
}
