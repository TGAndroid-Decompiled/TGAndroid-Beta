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
public final class una implements teb, xk7, at5, l4d, rkc, v05, e03, za4, vkc, la8, vg0, OnSuccessListener, ud, okb, vxa, CameraController.VideoTakeCallback, ty7, sv2, Vector.TLDeserializer, tsa {
    public final byte a;
    public final Object b;

    public una(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        int a;
        ukb ukbVar = (ukb) this.b;
        int i = 0;
        xv5 I0 = am.I0(kbdVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ukbVar.w.getLayoutParams();
        if (!ukbVar.c) {
            i = kbdVar.d();
        }
        marginLayoutParams.topMargin = i;
        if (ukbVar.c) {
            a = kbdVar.a.f(2).d;
        } else {
            a = kbdVar.a();
        }
        marginLayoutParams.bottomMargin = a;
        marginLayoutParams.leftMargin = I0.a;
        marginLayoutParams.rightMargin = I0.c;
        ikb ikbVar = ukbVar.s;
        if (ikbVar != null) {
            ikbVar.requestLayout();
        }
        jkb jkbVar = ukbVar.w;
        if (jkbVar != null) {
            jkbVar.requestLayout();
        }
        return kbd.b;
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void a(String str) {
        era eraVar = ((coa) this.b).d;
        era.b(eraVar).q(eraVar.m1, str, new wna(eraVar, (byte) 1));
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int v;
        ca7 ca7Var;
        z99 y;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                hra hraVar = (hra) obj;
                ImageReceiver imageReceiver2 = hraVar.d;
                ImageReceiver imageReceiver3 = hraVar.c;
                if (z && !z2 && (ca7Var = hraVar.n) != null && ca7Var.u2() && imageReceiver3.n() != null) {
                    if (imageReceiver2.n() != null) {
                        imageReceiver2.n().recycle();
                    }
                    imageReceiver2.f0(Utilities.D(imageReceiver3.n(), false));
                }
                if (z && !z2 && hraVar.x0 && imageReceiver3.n() != null) {
                    int J0 = am.J0(imageReceiver3.n());
                    hraVar.a = J0;
                    CheckBoxBase checkBoxBase = hraVar.Q;
                    if (checkBoxBase != null && checkBoxBase.x != (v = jwb.v(J0, jwb.r1(0.25f, -1)))) {
                        checkBoxBase.x = v;
                        checkBoxBase.b();
                        return;
                    }
                    return;
                }
                return;
            default:
                dcb dcbVar = (dcb) obj;
                if (z && !z2 && (y = imageReceiver.y()) != null) {
                    dcbVar.q(y);
                    return;
                }
                return;
        }
    }

    @Override
    public final void accept(Object obj) {
        ((yt5) this.b).c((w63) obj);
    }

    @Override
    public final void b(Canvas canvas) {
        zwa zwaVar = (zwa) this.b;
        canvas.save();
        canvas.translate(zwaVar.a.getX(), zwaVar.a.getY());
        zwaVar.a.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void c(float f, Canvas canvas, RectF rectF, boolean z) {
        Path path = (Path) this.b;
        if (z) {
            return;
        }
        path.rewind();
        float pow = (float) Math.pow(f, 2.0d);
        path.addCircle((rectF.right + am.M(7.0f)) - (am.M(14.0f) * pow), (rectF.bottom + am.M(7.0f)) - (am.M(14.0f) * pow), am.M(11.0f), Path.Direction.CW);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    @Override
    public final void d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                qkc qkcVar = (qkc) obj;
                if (i == 1) {
                    qkcVar.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    qkcVar.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            case 10:
                iz4 iz4Var = (iz4) obj;
                if (i == 1) {
                    iz4Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    iz4Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            default:
                og2 og2Var = (og2) obj;
                if (i == 1) {
                    og2Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    og2Var.a(Boolean.FALSE, null);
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
            case 26:
                lambda$readParams$0 = ((TLRPC.TL_stickerSet) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$0;
            default:
                lambda$readParams$02 = ((TLRPC.TL_stickerSet_layer143) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$02;
        }
    }

    @Override
    public final void e(int i, int i2) {
        bva bvaVar = (bva) this.b;
        bvaVar.x = i;
        bvaVar.y = i2;
        yua yuaVar = bvaVar.M;
        if (yuaVar != null) {
            yuaVar.invalidate();
        }
    }

    @Override
    public final float f(RecyclerView recyclerView) {
        return vsa.j(recyclerView);
    }

    @Override
    public final Object g(Integer num, Object obj) {
        return (CharSequence) ((ub) this.b).a((Integer) obj);
    }

    @Override
    public final void h(boolean z) {
        feb febVar = (feb) this.b;
        if (z) {
            febVar.p(30, false);
        }
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e S;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 8:
                ((o5b) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                return;
            case 12:
                q7b q7bVar = (q7b) obj3;
                ggc ggcVar = (ggc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                Object obj4 = ggcVar.H;
                if (obj4 instanceof TL_stars.StarsTransaction) {
                    t7b.m1(q7bVar.getContext(), false, 0L, q7bVar.c, (TL_stars.StarsTransaction) ggcVar.H, q7bVar.b);
                    return;
                } else if ((obj4 instanceof TL_wallet.walletTransaction) && (S = LaunchActivity.S()) != null) {
                    S.presentFragment(new hzc());
                    return;
                } else {
                    return;
                }
            default:
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                ((knb) obj3).b0((ggc) obj);
                return;
        }
    }

    @Override
    public final RecyclerView j(View view) {
        ((s7b) this.b).getClass();
        return ((q7b) view).a;
    }

    @Override
    public final void k(qxa qxaVar, float f, float f2) {
        ofb ofbVar;
        nfb nfbVar = (nfb) this.b;
        if (!nfbVar.v.y) {
            qxaVar.q = new mfb(nfbVar, (byte) 2);
            float sqrt = (float) Math.sqrt(Math.pow(ofbVar.getHeight(), 2.0d) + Math.pow(ofbVar.getWidth(), 2.0d));
            ArrayList arrayList = nfbVar.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((qxa) obj).j(f, f2, sqrt, false);
            }
        }
    }

    @Override
    public final void l(long j) {
        ((q2b) this.b).f();
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        bjb bjbVar = (bjb) this.b;
        bkb bkbVar = bjbVar.a;
        qd9 qd9Var = bkbVar.P0;
        int i = bkbVar.c;
        if (qd9Var != null) {
            qd9Var.g(true);
        }
        if (bkbVar.q0()) {
            bkbVar.s.d();
        }
        if (bkbVar.H1 != null && bkbVar.C0 != null) {
            bkbVar.R1 = false;
            bkbVar.S1 = false;
            rd1 rd1Var = bkbVar.D0;
            if (rd1Var != null) {
                rd1Var.g(false);
            }
            if (j <= 800) {
                bkbVar.f(false, true);
                bkbVar.d0(false);
                bkbVar.K0.b(false, true);
                qd9 qd9Var2 = bkbVar.P0;
                if (qd9Var2 != null) {
                    qd9Var2.g(true);
                }
                try {
                    bkbVar.H1.delete();
                    bkbVar.H1 = null;
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                if (str != null) {
                    try {
                        new File(str).delete();
                        return;
                    } catch (Exception e2) {
                        lf4.g(e2, true);
                        return;
                    }
                }
                return;
            }
            bkbVar.i0(false, true);
            kgb o = kgb.o(bkbVar.H1, str, j);
            o.J0 = bkbVar.w0;
            o.K0 = bkbVar.x0;
            o.A();
            bkbVar.f(false, true);
            bkbVar.d0(false);
            bkbVar.K0.b(false, true);
            qd9 qd9Var3 = bkbVar.P0;
            if (qd9Var3 != null) {
                qd9Var3.g(true);
            }
            if (bkbVar.B0.i()) {
                bkbVar.H1 = null;
                o.P = 1.0f;
                if (bkbVar.B0.l(o)) {
                    kgb a = kgb.a(bkbVar.B0.getLayout(), bkbVar.B0.getContent());
                    bkbVar.L1 = a;
                    gib.a(i, a);
                    bkbVar.M1 = false;
                    int videoWidth = bkbVar.C0.getVideoWidth();
                    int videoHeight = bkbVar.C0.getVideoHeight();
                    if (videoWidth > 0 && videoHeight > 0) {
                        kgb kgbVar = bkbVar.L1;
                        kgbVar.k0 = videoWidth;
                        kgbVar.l0 = videoHeight;
                        kgbVar.z();
                    }
                }
                bkbVar.m0(true);
                return;
            }
            bkbVar.L1 = o;
            gib.a(i, o);
            bkbVar.M1 = false;
            int videoWidth2 = bkbVar.C0.getVideoWidth();
            int videoHeight2 = bkbVar.C0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                kgb kgbVar2 = bkbVar.L1;
                kgbVar2.k0 = videoWidth2;
                kgbVar2.l0 = videoHeight2;
                kgbVar2.z();
            }
            bkbVar.K(new zib(bjbVar, (byte) 3), 0L);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 14:
                r71 r71Var = (r71) obj2;
                kmb kmbVar = (kmb) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < kmbVar.a.size(); i++) {
                    jmb jmbVar = (jmb) kmbVar.a.get(i);
                    ?? obj3 = new Object();
                    obj3.a = jmbVar.a;
                    obj3.b = jmbVar.d;
                    obj3.c = jmbVar.e;
                    obj3.d = jmbVar.b;
                    obj3.e = jmbVar.c;
                    arrayList.add(obj3);
                }
                r71Var.a(arrayList);
                return;
            default:
                sbb sbbVar = (sbb) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    lf4.b("objimg: no objects");
                    return;
                }
                int i2 = ((ur5) list.get(0)).c;
                String[] strArr = y3f.a;
                String str = null;
                if (strArr == null) {
                    strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                    y3f.a = strArr;
                }
                if (i2 >= 0 && i2 < strArr.length) {
                    str = strArr[i2];
                }
                sbbVar.d0 = str;
                StringBuilder sb = new StringBuilder("objimg: detected #");
                sb.append(((ur5) list.get(0)).c);
                sb.append(" ");
                sb.append(sbbVar.d0);
                sb.append(" ");
                gp9.s(((ur5) list.get(0)).a, sb);
                ay3.g(sbbVar.d0);
                return;
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 17:
                cdb cdbVar = (cdb) obj;
                cdbVar.e.presentFragment(new StickersActivity(cdbVar.d ? 1 : 0, null));
                ceVar.dismiss();
                return;
            case 18:
                am.w1((ddb) obj);
                ceVar.dismiss();
                return;
            default:
                ThemeActivity themeActivity = ((twb) obj).a;
                if (am.R1()) {
                    i2 = 18;
                } else {
                    i2 = 16;
                }
                boolean E0 = themeActivity.E0(i2);
                boolean z = true;
                if (themeActivity.D0(17, true)) {
                    E0 = true;
                }
                if (E0) {
                    themeActivity.a.h(ThemeActivity.n0(themeActivity), new Object());
                    themeActivity.a.h(ThemeActivity.d0(themeActivity), new Object());
                }
                if (themeActivity.c != null) {
                    iwb P0 = jwb.P0("Blue");
                    iwb C0 = jwb.C0();
                    SparseArray sparseArray = P0.b0;
                    byte b2 = jwb.n;
                    hwb hwbVar = (hwb) sparseArray.get(b2);
                    if (hwbVar != null) {
                        dwb dwbVar = new dwb();
                        dwbVar.c = "d";
                        dwbVar.a = "Blue_99_wp.jpg";
                        dwbVar.b = "Blue_99_wp.jpg";
                        hwbVar.y = dwbVar;
                        P0.v(dwbVar);
                    }
                    if (P0 != C0) {
                        P0.u(b2);
                        jwb.z1(P0, true, false, true, false, false);
                        themeActivity.c.I1(P0, null);
                        themeActivity.c.C0(0);
                        return;
                    } else if (P0.Z != b2) {
                        if (themeActivity.f != 1) {
                            z = false;
                        }
                        jwb.K1(C0, z, b2, null);
                        themeActivity.a.g(themeActivity.r0);
                        return;
                    } else {
                        jwb.u1(true);
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        View view = ((f3b) this.b).b;
        if (view instanceof mm1) {
            ((mm1) view).T();
        } else {
            view.invalidate();
        }
    }

    @Override
    public final void r(RecyclerView recyclerView) {
        gp9.d(recyclerView);
    }

    @Override
    public final void y0(int i, Drawable drawable) {
        byte b = this.a;
    }

    private final void o(ImageReceiver imageReceiver) {
    }

    private final void s(ImageReceiver imageReceiver) {
    }

    private final void m(int i, Drawable drawable) {
    }

    private final void n(int i, Drawable drawable) {
    }

    @Override
    public final void I(float f, int i) {
    }
}
