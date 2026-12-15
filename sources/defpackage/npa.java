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
public final class npa implements yl7, yt5, q6d, tmc, o15, r03, qb4, xmc, rb8, vg0, OnSuccessListener, vd, kmb, iza, CameraController.VideoTakeCallback, wz7, ew2, Vector.TLDeserializer, gua {
    public final byte a;
    public final Object b;

    public npa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(String str) {
        rsa rsaVar = ((ppa) this.b).d;
        rsa.b(rsaVar).q(rsaVar.m1, str, new ipa(rsaVar, (byte) 1));
    }

    @Override
    public final void accept(Object obj) {
        ((wu5) this.b).c((k73) obj);
    }

    @Override
    public final void b(Canvas canvas) {
        mya myaVar = (mya) this.b;
        canvas.save();
        canvas.translate(myaVar.a.getX(), myaVar.a.getY());
        myaVar.a.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                smc smcVar = (smc) obj;
                if (i == 1) {
                    smcVar.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    smcVar.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            case 9:
                zz4 zz4Var = (zz4) obj;
                if (i == 1) {
                    zz4Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    zz4Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            default:
                xg2 xg2Var = (xg2) obj;
                if (i == 1) {
                    xg2Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    xg2Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final float d(RecyclerView recyclerView) {
        return iua.j(recyclerView);
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLRPC.PhotoSize lambda$readParams$0;
        TLRPC.PhotoSize lambda$readParams$02;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 25:
                lambda$readParams$0 = ((TLRPC.TL_stickerSet) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$0;
            default:
                lambda$readParams$02 = ((TLRPC.TL_stickerSet_layer143) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$02;
        }
    }

    @Override
    public final void e(dza dzaVar, float f, float f2) {
        ehb ehbVar;
        dhb dhbVar = (dhb) this.b;
        if (!dhbVar.v.y) {
            dzaVar.q = new chb(dhbVar, (byte) 2);
            float sqrt = (float) Math.sqrt(Math.pow(ehbVar.getHeight(), 2.0d) + Math.pow(ehbVar.getWidth(), 2.0d));
            ArrayList arrayList = dhbVar.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((dza) obj).j(f, f2, sqrt, false);
            }
        }
    }

    @Override
    public final Object f(Integer num, Object obj) {
        return (CharSequence) ((vb) this.b).a((Integer) obj);
    }

    @Override
    public final void g(float f, Canvas canvas, RectF rectF, boolean z) {
        Path path = (Path) this.b;
        if (z) {
            return;
        }
        path.rewind();
        float pow = (float) Math.pow(f, 2.0d);
        path.addCircle((rectF.right + bm.M(7.0f)) - (bm.M(14.0f) * pow), (rectF.bottom + bm.M(7.0f)) - (bm.M(14.0f) * pow), bm.M(11.0f), Path.Direction.CW);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    @Override
    public final RecyclerView h(View view) {
        ((j9b) this.b).getClass();
        return ((h9b) view).a;
    }

    @Override
    public final void i(int i, int i2) {
        nwa nwaVar = (nwa) this.b;
        nwaVar.x = i;
        nwaVar.y = i2;
        kwa kwaVar = nwaVar.M;
        if (kwaVar != null) {
            kwaVar.invalidate();
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e S;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                ((e7b) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                return;
            case 11:
                h9b h9bVar = (h9b) obj3;
                iic iicVar = (iic) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                Object obj4 = iicVar.H;
                if (obj4 instanceof TL_stars.StarsTransaction) {
                    k9b.m1(h9bVar.getContext(), false, 0L, h9bVar.c, (TL_stars.StarsTransaction) iicVar.H, h9bVar.b);
                    return;
                } else if ((obj4 instanceof TL_wallet.walletTransaction) && (S = LaunchActivity.S()) != null) {
                    S.presentFragment(new k1d());
                    return;
                } else {
                    return;
                }
            default:
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                ((gpb) obj3).b0((iic) obj);
                return;
        }
    }

    @Override
    public final void m(long j) {
        ((g4b) this.b).f();
    }

    @Override
    public final void o(de deVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 16:
                seb sebVar = (seb) obj;
                sebVar.e.presentFragment(new StickersActivity(sebVar.d ? 1 : 0, null));
                deVar.dismiss();
                return;
            case 17:
                bm.w1((ueb) obj);
                deVar.dismiss();
                return;
            case 28:
                ThemeActivity themeActivity = ((oyb) obj).a;
                if (bm.R1()) {
                    i2 = 18;
                } else {
                    i2 = 16;
                }
                boolean F0 = themeActivity.F0(i2);
                if (themeActivity.E0(17, true)) {
                    F0 = true;
                }
                if (F0) {
                    themeActivity.a.h(ThemeActivity.n0(themeActivity), new Object());
                    themeActivity.a.h(ThemeActivity.d0(themeActivity), new Object());
                }
                if (themeActivity.c != null) {
                    dyb O0 = eyb.O0("Blue");
                    dyb A0 = eyb.A0();
                    SparseArray sparseArray = O0.b0;
                    byte b2 = eyb.n;
                    cyb cybVar = (cyb) sparseArray.get(b2);
                    if (cybVar != null) {
                        zxb zxbVar = new zxb();
                        zxbVar.c = "d";
                        zxbVar.a = "Blue_99_wp.jpg";
                        zxbVar.b = "Blue_99_wp.jpg";
                        cybVar.y = zxbVar;
                        O0.v(zxbVar);
                    }
                    if (O0 != A0) {
                        O0.u(b2);
                        eyb.x1(O0, true, false, true, false, false);
                        themeActivity.c.I1(O0, null);
                        themeActivity.c.D0(0);
                        return;
                    } else if (O0.Z != b2) {
                        if (themeActivity.f == 1) {
                            z = true;
                        }
                        eyb.J1(A0, z, b2, null);
                        themeActivity.a.g(themeActivity.v0);
                        return;
                    } else {
                        eyb.s1(true);
                        return;
                    }
                }
                return;
            default:
                y0c y0cVar = ((c0c) obj).a;
                dyb dybVar = y0cVar.g0;
                eyb.h0(dybVar, y0cVar.w, true);
                eyb.o();
                eyb.r1(false, false);
                sv7.e().k(276, dybVar, Boolean.valueOf(y0cVar.h0), null, -1);
                y0cVar.finishFragment();
                return;
        }
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        xkb xkbVar = (xkb) this.b;
        xlb xlbVar = xkbVar.a;
        we9 we9Var = xlbVar.P0;
        int i = xlbVar.c;
        if (we9Var != null) {
            we9Var.g(true);
        }
        if (xlbVar.q0()) {
            xlbVar.s.d();
        }
        if (xlbVar.H1 != null && xlbVar.C0 != null) {
            xlbVar.R1 = false;
            xlbVar.S1 = false;
            ud1 ud1Var = xlbVar.D0;
            if (ud1Var != null) {
                ud1Var.h(false);
            }
            if (j <= 800) {
                xlbVar.f(false, true);
                xlbVar.d0(false);
                xlbVar.K0.b(false, true);
                we9 we9Var2 = xlbVar.P0;
                if (we9Var2 != null) {
                    we9Var2.g(true);
                }
                try {
                    xlbVar.H1.delete();
                    xlbVar.H1 = null;
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                if (str != null) {
                    try {
                        new File(str).delete();
                        return;
                    } catch (Exception e2) {
                        cg4.g(e2, true);
                        return;
                    }
                }
                return;
            }
            xlbVar.i0(false, true);
            gib o = gib.o(xlbVar.H1, str, j);
            o.J0 = xlbVar.w0;
            o.K0 = xlbVar.x0;
            o.A();
            xlbVar.f(false, true);
            xlbVar.d0(false);
            xlbVar.K0.b(false, true);
            we9 we9Var3 = xlbVar.P0;
            if (we9Var3 != null) {
                we9Var3.g(true);
            }
            if (xlbVar.B0.i()) {
                xlbVar.H1 = null;
                o.P = 1.0f;
                if (xlbVar.B0.l(o)) {
                    gib a = gib.a(xlbVar.B0.getLayout(), xlbVar.B0.getContent());
                    xlbVar.L1 = a;
                    dkb.a(i, a);
                    xlbVar.M1 = false;
                    int videoWidth = xlbVar.C0.getVideoWidth();
                    int videoHeight = xlbVar.C0.getVideoHeight();
                    if (videoWidth > 0 && videoHeight > 0) {
                        gib gibVar = xlbVar.L1;
                        gibVar.k0 = videoWidth;
                        gibVar.l0 = videoHeight;
                        gibVar.z();
                    }
                }
                xlbVar.m0(true);
                return;
            }
            xlbVar.L1 = o;
            dkb.a(i, o);
            xlbVar.M1 = false;
            int videoWidth2 = xlbVar.C0.getVideoWidth();
            int videoHeight2 = xlbVar.C0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                gib gibVar2 = xlbVar.L1;
                gibVar2.k0 = videoWidth2;
                gibVar2.l0 = videoHeight2;
                gibVar2.z();
            }
            xlbVar.K(new vkb(xkbVar, (byte) 3), 0L);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                u71 u71Var = (u71) obj2;
                gob gobVar = (gob) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < gobVar.a.size(); i++) {
                    fob fobVar = (fob) gobVar.a.get(i);
                    ?? obj3 = new Object();
                    obj3.a = fobVar.a;
                    obj3.b = fobVar.d;
                    obj3.c = fobVar.e;
                    obj3.d = fobVar.b;
                    obj3.e = fobVar.c;
                    arrayList.add(obj3);
                }
                u71Var.a(arrayList);
                return;
            default:
                jdb jdbVar = (jdb) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    cg4.b("objimg: no objects");
                    return;
                }
                int i2 = ((ss5) list.get(0)).c;
                String[] strArr = e6f.a;
                String str = null;
                if (strArr == null) {
                    strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                    e6f.a = strArr;
                }
                if (i2 >= 0 && i2 < strArr.length) {
                    str = strArr[i2];
                }
                jdbVar.d0 = str;
                StringBuilder sb = new StringBuilder("objimg: detected #");
                sb.append(((ss5) list.get(0)).c);
                sb.append(" ");
                sb.append(jdbVar.d0);
                sb.append(" ");
                qs9.r(((ss5) list.get(0)).a, sb);
                ry3.g(jdbVar.d0);
                return;
        }
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void r(RecyclerView recyclerView) {
        qs9.d(recyclerView);
    }

    @Override
    public final pdd r1(View view, pdd pddVar) {
        int a;
        qmb qmbVar = (qmb) this.b;
        int i = 0;
        vw5 I0 = bm.I0(pddVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) qmbVar.w.getLayoutParams();
        if (!qmbVar.c) {
            i = pddVar.d();
        }
        marginLayoutParams.topMargin = i;
        if (qmbVar.c) {
            a = pddVar.a.f(2).d;
        } else {
            a = pddVar.a();
        }
        marginLayoutParams.bottomMargin = a;
        marginLayoutParams.leftMargin = I0.a;
        marginLayoutParams.rightMargin = I0.c;
        emb embVar = qmbVar.s;
        if (embVar != null) {
            embVar.requestLayout();
        }
        fmb fmbVar = qmbVar.w;
        if (fmbVar != null) {
            fmbVar.requestLayout();
        }
        return pdd.b;
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int s;
        bb7 bb7Var;
        eb9 y;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                usa usaVar = (usa) obj;
                ImageReceiver imageReceiver2 = usaVar.d;
                ImageReceiver imageReceiver3 = usaVar.c;
                if (z && !z2 && (bb7Var = usaVar.n) != null && bb7Var.u2() && imageReceiver3.n() != null) {
                    if (imageReceiver2.n() != null) {
                        imageReceiver2.n().recycle();
                    }
                    imageReceiver2.f0(Utilities.D(imageReceiver3.n(), false));
                }
                if (z && !z2 && usaVar.x0 && imageReceiver3.n() != null) {
                    int J0 = bm.J0(imageReceiver3.n());
                    usaVar.a = J0;
                    CheckBoxBase checkBoxBase = usaVar.Q;
                    if (checkBoxBase != null && checkBoxBase.x != (s = eyb.s(J0, eyb.p1(0.25f, -1)))) {
                        checkBoxBase.x = s;
                        checkBoxBase.b();
                        return;
                    }
                    return;
                }
                return;
            default:
                udb udbVar = (udb) obj;
                if (z && !z2 && (y = imageReceiver.y()) != null) {
                    udbVar.q(y);
                    return;
                }
                return;
        }
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        View view = ((v4b) this.b).b;
        if (view instanceof lm1) {
            ((lm1) view).Y();
        } else {
            view.invalidate();
        }
    }

    @Override
    public final void x(int i, Drawable drawable) {
        byte b = this.a;
    }

    private final void n(ImageReceiver imageReceiver) {
    }

    private final void p(ImageReceiver imageReceiver) {
    }

    private final void k(int i, Drawable drawable) {
    }

    private final void l(int i, Drawable drawable) {
    }

    @Override
    public final void E(float f, int i) {
    }
}
