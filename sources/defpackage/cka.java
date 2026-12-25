package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.StickersActivity;
public final class cka implements jn9, bpb, el2, os7, xz5, we, gid, wwc, v65, w23, fg4, axc, vi8, hi0, OnSuccessListener, hvb, d8b, CameraController.VideoTakeCallback, a78, ly2 {
    public final byte a;
    public final Object b;

    public cka(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final void a(String str) {
        a1b a1bVar = ((fya) this.b).d;
        a1b.b(a1bVar).q(a1bVar.c1, str, new zxa(a1bVar, (byte) 1));
    }

    @Override
    public final void accept(Object obj) {
        ((v06) this.b).c((p93) obj);
    }

    @Override
    public final void b(Canvas canvas) {
        h7b h7bVar = (h7b) this.b;
        canvas.save();
        canvas.translate(h7bVar.a.getX(), h7bVar.a.getY());
        h7bVar.a.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 13:
                vwc vwcVar = (vwc) obj;
                if (i == 1) {
                    vwcVar.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    vwcVar.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            case 14:
                e55 e55Var = (e55) obj;
                if (i == 1) {
                    e55Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    e55Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            default:
                cj2 cj2Var = (cj2) obj;
                if (i == 1) {
                    cj2Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    cj2Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void d(int i, int i2) {
        j5b j5bVar = (j5b) this.b;
        j5bVar.x = i;
        j5bVar.y = i2;
        g5b g5bVar = j5bVar.P;
        if (g5bVar != null) {
            g5bVar.invalidate();
        }
    }

    @Override
    public final void e() {
        mwa mwaVar = (mwa) this.b;
        float progress = 1.0f - (mwaVar.d.getProgress() * 0.143f);
        yg0 yg0Var = mwaVar.a;
        yg0Var.setScaleX(progress);
        yg0Var.setScaleY(progress);
        mwaVar.invalidate();
    }

    @Override
    public final void f(float r18, float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cka.f(float, float, int, android.view.View):void");
    }

    @Override
    public final void g(z7b z7bVar, float f, float f2) {
        xpb xpbVar;
        wpb wpbVar = (wpb) this.b;
        if (!wpbVar.v.y) {
            z7bVar.q = new vpb(wpbVar, (byte) 2);
            float sqrt = (float) Math.sqrt(Math.pow(xpbVar.getHeight(), 2.0d) + Math.pow(xpbVar.getWidth(), 2.0d));
            ArrayList arrayList = wpbVar.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((z7b) obj).j(f, f2, sqrt, false);
            }
        }
    }

    @Override
    public final void h(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                lla llaVar = (lla) obj;
                if (llaVar != null) {
                    llaVar.c();
                    return;
                }
                return;
            default:
                nob nobVar = (nob) obj;
                if (z) {
                    nobVar.p(30, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final Object i(Integer num, Object obj) {
        return (CharSequence) ((vb) this.b).a((Integer) obj);
    }

    @Override
    public final void j(float f, Canvas canvas, RectF rectF, boolean z) {
        Path path = (Path) this.b;
        if (z) {
            return;
        }
        path.rewind();
        float pow = (float) Math.pow(f, 2.0d);
        path.addCircle((rectF.right + cn.M(7.0f)) - (cn.M(14.0f) * pow), (rectF.bottom + cn.M(7.0f)) - (cn.M(14.0f) * pow), cn.M(11.0f), Path.Direction.CW);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    @Override
    public final void l(long j) {
        ((bdb) this.b).g();
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e T;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 12:
                ((zfb) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                return;
            case 16:
                bib bibVar = (bib) obj3;
                yrc yrcVar = (yrc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                Object obj4 = yrcVar.H;
                if (obj4 instanceof TL_stars.StarsTransaction) {
                    eib.t1(bibVar.getContext(), false, 0L, bibVar.c, (TL_stars.StarsTransaction) yrcVar.H, bibVar.b);
                    return;
                } else if ((obj4 instanceof TL_wallet.walletTransaction) && (T = LaunchActivity.T()) != null) {
                    T.presentFragment(new ycd());
                    return;
                } else {
                    return;
                }
            default:
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                ((dyb) obj3).h0((yrc) obj);
                return;
        }
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        utb utbVar = (utb) this.b;
        uub uubVar = utbVar.a;
        nm9 nm9Var = uubVar.S0;
        int i = uubVar.c;
        if (nm9Var != null) {
            nm9Var.g(true);
        }
        if (uubVar.q0()) {
            uubVar.s.d();
        }
        if (uubVar.K1 != null && uubVar.F0 != null) {
            uubVar.U1 = false;
            uubVar.V1 = false;
            jf1 jf1Var = uubVar.G0;
            if (jf1Var != null) {
                jf1Var.g(false);
            }
            if (j <= 800) {
                uubVar.f(false, true);
                uubVar.d0(false);
                uubVar.N0.b(false, true);
                nm9 nm9Var2 = uubVar.S0;
                if (nm9Var2 != null) {
                    nm9Var2.g(true);
                }
                try {
                    uubVar.K1.delete();
                    uubVar.K1 = null;
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                if (str != null) {
                    try {
                        new File(str).delete();
                        return;
                    } catch (Exception e2) {
                        rk4.g(e2, true);
                        return;
                    }
                }
                return;
            }
            uubVar.i0(false, true);
            crb o = crb.o(uubVar.K1, str, j);
            o.J0 = uubVar.z0;
            o.K0 = uubVar.A0;
            o.A();
            uubVar.f(false, true);
            uubVar.d0(false);
            uubVar.N0.b(false, true);
            nm9 nm9Var3 = uubVar.S0;
            if (nm9Var3 != null) {
                nm9Var3.g(true);
            }
            if (uubVar.E0.i()) {
                uubVar.K1 = null;
                o.P = 1.0f;
                if (uubVar.E0.l(o)) {
                    crb a = crb.a(uubVar.E0.getLayout(), uubVar.E0.getContent());
                    uubVar.O1 = a;
                    atb.a(i, a);
                    uubVar.P1 = false;
                    int videoWidth = uubVar.F0.getVideoWidth();
                    int videoHeight = uubVar.F0.getVideoHeight();
                    if (videoWidth > 0 && videoHeight > 0) {
                        crb crbVar = uubVar.O1;
                        crbVar.k0 = videoWidth;
                        crbVar.l0 = videoHeight;
                        crbVar.z();
                    }
                }
                uubVar.m0(true);
                return;
            }
            uubVar.O1 = o;
            atb.a(i, o);
            uubVar.P1 = false;
            int videoWidth2 = uubVar.F0.getVideoWidth();
            int videoHeight2 = uubVar.F0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                crb crbVar2 = uubVar.O1;
                crbVar2.k0 = videoWidth2;
                crbVar2.l0 = videoHeight2;
                crbVar2.z();
            }
            uubVar.K(new stb(utbVar, (byte) 3), 0L);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 18:
                j91 j91Var = (j91) obj2;
                exb exbVar = (exb) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < exbVar.a.size(); i++) {
                    dxb dxbVar = (dxb) exbVar.a.get(i);
                    ?? obj3 = new Object();
                    obj3.a = dxbVar.a;
                    obj3.b = dxbVar.d;
                    obj3.c = dxbVar.e;
                    obj3.d = dxbVar.b;
                    obj3.e = dxbVar.c;
                    arrayList.add(obj3);
                }
                j91Var.a(arrayList);
                return;
            default:
                cmb cmbVar = (cmb) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    rk4.b("objimg: no objects");
                    return;
                }
                int i2 = ((sy5) list.get(0)).c;
                String[] strArr = gif.a;
                String str = null;
                if (strArr == null) {
                    strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                    gif.a = strArr;
                }
                if (i2 >= 0 && i2 < strArr.length) {
                    str = strArr[i2];
                }
                cmbVar.g0 = str;
                StringBuilder sb = new StringBuilder("objimg: detected #");
                sb.append(((sy5) list.get(0)).c);
                sb.append(" ");
                sb.append(cmbVar.g0);
                sb.append(" ");
                hd9.r(((sy5) list.get(0)).a, sb);
                s24.g(cmbVar.g0);
                return;
        }
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int s;
        qh7 qh7Var;
        vi9 x;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                d1b d1bVar = (d1b) obj;
                ImageReceiver imageReceiver2 = d1bVar.d;
                ImageReceiver imageReceiver3 = d1bVar.c;
                if (z && !z2 && (qh7Var = d1bVar.n) != null && qh7Var.C2() && imageReceiver3.m() != null) {
                    if (imageReceiver2.m() != null) {
                        imageReceiver2.m().recycle();
                    }
                    imageReceiver2.e0(Utilities.D(imageReceiver3.m(), false));
                }
                if (z && !z2 && d1bVar.A0 && imageReceiver3.m() != null) {
                    int K0 = cn.K0(imageReceiver3.m());
                    d1bVar.a = K0;
                    CheckBoxBase checkBoxBase = d1bVar.V;
                    if (checkBoxBase != null && checkBoxBase.x != (s = d7c.s(K0, d7c.q1(0.25f, -1)))) {
                        checkBoxBase.x = s;
                        checkBoxBase.b();
                        return;
                    }
                    return;
                }
                return;
            default:
                nmb nmbVar = (nmb) obj;
                if (z && !z2 && (x = imageReceiver.x()) != null) {
                    nmbVar.q(x);
                    return;
                }
                return;
        }
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        View view = ((pdb) this.b).b;
        if (view instanceof do1) {
            ((do1) view).V();
        } else {
            view.invalidate();
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                ((e3b) obj).getMessagesController().P3(1);
                return;
            case 21:
                lnb lnbVar = (lnb) obj;
                lnbVar.e.presentFragment(new StickersActivity(lnbVar.d ? 1 : 0, null));
                efVar.dismiss();
                return;
            default:
                cn.x1((mnb) obj);
                efVar.dismiss();
                return;
        }
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        int a;
        nvb nvbVar = (nvb) this.b;
        int i = 0;
        x26 J0 = cn.J0(ipdVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nvbVar.w.getLayoutParams();
        if (!nvbVar.c) {
            i = ipdVar.d();
        }
        marginLayoutParams.topMargin = i;
        if (nvbVar.c) {
            a = ipdVar.a.f(2).d;
        } else {
            a = ipdVar.a();
        }
        marginLayoutParams.bottomMargin = a;
        marginLayoutParams.leftMargin = J0.a;
        marginLayoutParams.rightMargin = J0.c;
        bvb bvbVar = nvbVar.s;
        if (bvbVar != null) {
            bvbVar.requestLayout();
        }
        cvb cvbVar = nvbVar.w;
        if (cvbVar != null) {
            cvbVar.requestLayout();
        }
        return ipd.b;
    }

    private final void o(ImageReceiver imageReceiver) {
    }

    private final void p(ImageReceiver imageReceiver) {
    }

    private final void k(int i, Drawable drawable) {
    }

    private final void n(int i, Drawable drawable) {
    }

    @Override
    public final void u0(float f, int i) {
    }

    @Override
    public final void x(View view, float f, float f2) {
    }
}
