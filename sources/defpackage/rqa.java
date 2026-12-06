package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.ThemeActivity;
public final class rqa implements xr5, a4d, gkc, wz4, c03, wa4, kkc, p98, qg0, OnSuccessListener, td, xjb, fxa, CameraController.VideoTakeCallback, by7, ov2, Vector.TLDeserializer, esa {
    public final byte a;
    public final Object b;

    public rqa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void D(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void a(Canvas canvas) {
        jwa jwaVar = (jwa) this.b;
        canvas.save();
        canvas.translate(jwaVar.a.getX(), jwaVar.a.getY());
        jwaVar.a.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void accept(Object obj) {
        ((vs5) this.b).c((s63) obj);
    }

    @Override
    public final float b(RecyclerView recyclerView) {
        return gsa.j(recyclerView);
    }

    @Override
    public final void c(float f, Canvas canvas, RectF rectF, boolean z) {
        Path path = (Path) this.b;
        if (z) {
            return;
        }
        path.rewind();
        float pow = (float) Math.pow(f, 2.0d);
        path.addCircle((rectF.right + ul.M(7.0f)) - (ul.M(14.0f) * pow), (rectF.bottom + ul.M(7.0f)) - (ul.M(14.0f) * pow), ul.M(11.0f), Path.Direction.CW);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    @Override
    public final void d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                fkc fkcVar = (fkc) obj;
                if (i == 1) {
                    fkcVar.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    fkcVar.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            case 8:
                gz4 gz4Var = (gz4) obj;
                if (i == 1) {
                    gz4Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    gz4Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            default:
                lg2 lg2Var = (lg2) obj;
                if (i == 1) {
                    lg2Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    lg2Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLRPC.PhotoSize lambda$readParams$0;
        TLRPC.PhotoSize lambda$readParams$02;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 24:
                lambda$readParams$0 = ((TLRPC.TL_stickerSet) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$0;
            default:
                lambda$readParams$02 = ((TLRPC.TL_stickerSet_layer143) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$02;
        }
    }

    @Override
    public final void e(axa axaVar, float f, float f2) {
        yeb yebVar;
        xeb xebVar = (xeb) this.b;
        if (!xebVar.v.y) {
            axaVar.q = new web(xebVar, (byte) 2);
            float sqrt = (float) Math.sqrt(Math.pow(yebVar.getHeight(), 2.0d) + Math.pow(yebVar.getWidth(), 2.0d));
            ArrayList arrayList = xebVar.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((axa) obj).j(f, f2, sqrt, false);
            }
        }
    }

    @Override
    public final Object f(Integer num, Object obj) {
        return (CharSequence) ((ub) this.b).a((Integer) obj);
    }

    @Override
    public final RecyclerView g(View view) {
        ((b7b) this.b).getClass();
        return ((z6b) view).a;
    }

    @Override
    public final void h(int i, int i2) {
        kua kuaVar = (kua) this.b;
        kuaVar.x = i;
        kuaVar.y = i2;
        hua huaVar = kuaVar.M;
        if (huaVar != null) {
            huaVar.invalidate();
        }
    }

    @Override
    public final void i(long j) {
        ((a2b) this.b).f();
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e S;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 6:
                ((x4b) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                return;
            case 10:
                z6b z6bVar = (z6b) obj3;
                yfc yfcVar = (yfc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                Object obj4 = yfcVar.H;
                if (obj4 instanceof TL_stars.StarsTransaction) {
                    c7b.l1(z6bVar.getContext(), false, 0L, z6bVar.c, (TL_stars.StarsTransaction) yfcVar.H, z6bVar.b);
                    return;
                } else if ((obj4 instanceof TL_wallet.walletTransaction) && (S = LaunchActivity.S()) != null) {
                    S.presentFragment(new wyc());
                    return;
                } else {
                    return;
                }
            case 23:
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                ((smb) obj3).a0((yfc) obj);
                return;
            default:
                Integer num3 = (Integer) number;
                Float f5 = (Float) serializable;
                Float f6 = (Float) serializable2;
                ((p0c) obj3).a0((yfc) obj, (View) obj2);
                return;
        }
    }

    @Override
    public final void o(RecyclerView recyclerView) {
        to9.d(recyclerView);
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        kib kibVar = (kib) this.b;
        kjb kjbVar = kibVar.a;
        uc9 uc9Var = kjbVar.P0;
        int i = kjbVar.c;
        if (uc9Var != null) {
            uc9Var.g(true);
        }
        if (kjbVar.q0()) {
            kjbVar.s.d();
        }
        if (kjbVar.H1 != null && kjbVar.C0 != null) {
            kjbVar.R1 = false;
            kjbVar.S1 = false;
            md1 md1Var = kjbVar.D0;
            if (md1Var != null) {
                md1Var.g(false);
            }
            if (j <= 800) {
                kjbVar.f(false, true);
                kjbVar.d0(false);
                kjbVar.K0.b(false, true);
                uc9 uc9Var2 = kjbVar.P0;
                if (uc9Var2 != null) {
                    uc9Var2.g(true);
                }
                try {
                    kjbVar.H1.delete();
                    kjbVar.H1 = null;
                } catch (Exception e) {
                    if4.g(e, true);
                }
                if (str != null) {
                    try {
                        new File(str).delete();
                        return;
                    } catch (Exception e2) {
                        if4.g(e2, true);
                        return;
                    }
                }
                return;
            }
            kjbVar.i0(false, true);
            ufb o = ufb.o(kjbVar.H1, str, j);
            o.J0 = kjbVar.w0;
            o.K0 = kjbVar.x0;
            o.A();
            kjbVar.f(false, true);
            kjbVar.d0(false);
            kjbVar.K0.b(false, true);
            uc9 uc9Var3 = kjbVar.P0;
            if (uc9Var3 != null) {
                uc9Var3.g(true);
            }
            if (kjbVar.B0.i()) {
                kjbVar.H1 = null;
                o.P = 1.0f;
                if (kjbVar.B0.l(o)) {
                    ufb a = ufb.a(kjbVar.B0.getLayout(), kjbVar.B0.getContent());
                    kjbVar.L1 = a;
                    qhb.a(i, a);
                    kjbVar.M1 = false;
                    int videoWidth = kjbVar.C0.getVideoWidth();
                    int videoHeight = kjbVar.C0.getVideoHeight();
                    if (videoWidth > 0 && videoHeight > 0) {
                        ufb ufbVar = kjbVar.L1;
                        ufbVar.k0 = videoWidth;
                        ufbVar.l0 = videoHeight;
                        ufbVar.z();
                    }
                }
                kjbVar.m0(true);
                return;
            }
            kjbVar.L1 = o;
            qhb.a(i, o);
            kjbVar.M1 = false;
            int videoWidth2 = kjbVar.C0.getVideoWidth();
            int videoHeight2 = kjbVar.C0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                ufb ufbVar2 = kjbVar.L1;
                ufbVar2.k0 = videoWidth2;
                ufbVar2.l0 = videoHeight2;
                ufbVar2.z();
            }
            kjbVar.K(new iib(kibVar, (byte) 3), 0L);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                m71 m71Var = (m71) obj2;
                tlb tlbVar = (tlb) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < tlbVar.a.size(); i++) {
                    slb slbVar = (slb) tlbVar.a.get(i);
                    ?? obj3 = new Object();
                    obj3.a = slbVar.a;
                    obj3.b = slbVar.d;
                    obj3.c = slbVar.e;
                    obj3.d = slbVar.b;
                    obj3.e = slbVar.c;
                    arrayList.add(obj3);
                }
                m71Var.a(arrayList);
                return;
            default:
                bbb bbbVar = (bbb) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    if4.b("objimg: no objects");
                    return;
                }
                int i2 = ((rq5) list.get(0)).c;
                String[] strArr = k3f.a;
                String str = null;
                if (strArr == null) {
                    strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                    k3f.a = strArr;
                }
                if (i2 >= 0 && i2 < strArr.length) {
                    str = strArr[i2];
                }
                bbbVar.d0 = str;
                StringBuilder sb = new StringBuilder("objimg: detected #");
                sb.append(((rq5) list.get(0)).c);
                sb.append(" ");
                sb.append(bbbVar.d0);
                sb.append(" ");
                to9.s(((rq5) list.get(0)).a, sb);
                yx3.g(bbbVar.d0);
                return;
        }
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        View view = ((o2b) this.b).b;
        if (view instanceof km1) {
            ((km1) view).V();
        } else {
            view.invalidate();
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 15:
                kcb kcbVar = (kcb) obj;
                kcbVar.e.presentFragment(new StickersActivity(kcbVar.d ? 1 : 0, null));
                wdVar.dismiss();
                return;
            case 16:
                ul.v1((lcb) obj);
                wdVar.dismiss();
                return;
            case 27:
                ThemeActivity themeActivity = ((cwb) obj).a;
                if (ul.Q1()) {
                    i2 = 18;
                } else {
                    i2 = 16;
                }
                boolean D0 = themeActivity.D0(i2);
                if (themeActivity.C0(17, true)) {
                    D0 = true;
                }
                if (D0) {
                    themeActivity.a.h(ThemeActivity.m0(themeActivity), new Object());
                    themeActivity.a.h(ThemeActivity.c0(themeActivity), new Object());
                }
                if (themeActivity.c != null) {
                    rvb P0 = svb.P0("Blue");
                    rvb C0 = svb.C0();
                    SparseArray sparseArray = P0.b0;
                    byte b2 = svb.n;
                    qvb qvbVar = (qvb) sparseArray.get(b2);
                    if (qvbVar != null) {
                        mvb mvbVar = new mvb();
                        mvbVar.c = "d";
                        mvbVar.a = "Blue_99_wp.jpg";
                        mvbVar.b = "Blue_99_wp.jpg";
                        qvbVar.y = mvbVar;
                        P0.v(mvbVar);
                    }
                    if (P0 != C0) {
                        P0.u(b2);
                        svb.z1(P0, true, false, true, false, false);
                        themeActivity.c.I1(P0, null);
                        themeActivity.c.C0(0);
                        return;
                    } else if (P0.Z != b2) {
                        if (themeActivity.f == 1) {
                            z = true;
                        }
                        svb.K1(C0, z, b2, null);
                        themeActivity.a.g(themeActivity.r0);
                        return;
                    } else {
                        svb.u1(true);
                        return;
                    }
                }
                return;
            default:
                jyb jybVar = ((nxb) obj).a;
                rvb rvbVar = jybVar.g0;
                svb.j0(rvbVar, jybVar.w, true);
                svb.o();
                svb.t1(false, false);
                yt7.e().k(276, rvbVar, Boolean.valueOf(jybVar.h0), null, -1);
                jybVar.finishFragment();
                return;
        }
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        int a;
        dkb dkbVar = (dkb) this.b;
        int i = 0;
        uu5 I0 = ul.I0(zadVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dkbVar.w.getLayoutParams();
        if (!dkbVar.c) {
            i = zadVar.d();
        }
        marginLayoutParams.topMargin = i;
        if (dkbVar.c) {
            a = zadVar.a.f(2).d;
        } else {
            a = zadVar.a();
        }
        marginLayoutParams.bottomMargin = a;
        marginLayoutParams.leftMargin = I0.a;
        marginLayoutParams.rightMargin = I0.c;
        rjb rjbVar = dkbVar.s;
        if (rjbVar != null) {
            rjbVar.requestLayout();
        }
        sjb sjbVar = dkbVar.w;
        if (sjbVar != null) {
            sjbVar.requestLayout();
        }
        return zad.b;
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int v;
        k97 k97Var;
        d99 y;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                sqa sqaVar = (sqa) obj;
                ImageReceiver imageReceiver2 = sqaVar.d;
                ImageReceiver imageReceiver3 = sqaVar.c;
                if (z && !z2 && (k97Var = sqaVar.n) != null && k97Var.u2() && imageReceiver3.n() != null) {
                    if (imageReceiver2.n() != null) {
                        imageReceiver2.n().recycle();
                    }
                    imageReceiver2.f0(Utilities.D(imageReceiver3.n(), false));
                }
                if (z && !z2 && sqaVar.x0 && imageReceiver3.n() != null) {
                    int J0 = ul.J0(imageReceiver3.n());
                    sqaVar.a = J0;
                    CheckBoxBase checkBoxBase = sqaVar.Q;
                    if (checkBoxBase != null && checkBoxBase.x != (v = svb.v(J0, svb.r1(0.25f, -1)))) {
                        checkBoxBase.x = v;
                        checkBoxBase.b();
                        return;
                    }
                    return;
                }
                return;
            default:
                mbb mbbVar = (mbb) obj;
                if (z && !z2 && (y = imageReceiver.y()) != null) {
                    mbbVar.q(y);
                    return;
                }
                return;
        }
    }

    private final void m(ImageReceiver imageReceiver) {
    }

    private final void n(ImageReceiver imageReceiver) {
    }

    private final void j(int i, Drawable drawable) {
    }

    private final void l(int i, Drawable drawable) {
    }

    @Override
    public final void J(float f, int i) {
    }
}
