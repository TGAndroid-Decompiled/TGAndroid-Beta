package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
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
public final class uva implements dk2, cob, qr7, uy5, ahd, svc, r55, w13, df4, wvc, ki8, gh0, OnSuccessListener, wd, eub, f7b, CameraController.VideoTakeCallback, i68, kx2, Vector.TLDeserializer, c2b {
    public final byte a;
    public final Object b;

    public uva(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void E(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        int a;
        kub kubVar = (kub) this.b;
        int i = 0;
        u16 I0 = cm.I0(codVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) kubVar.w.getLayoutParams();
        if (!kubVar.c) {
            i = codVar.d();
        }
        marginLayoutParams.topMargin = i;
        if (kubVar.c) {
            a = codVar.a.f(2).d;
        } else {
            a = codVar.a();
        }
        marginLayoutParams.bottomMargin = a;
        marginLayoutParams.leftMargin = I0.a;
        marginLayoutParams.rightMargin = I0.c;
        ytb ytbVar = kubVar.s;
        if (ytbVar != null) {
            ytbVar.requestLayout();
        }
        ztb ztbVar = kubVar.w;
        if (ztbVar != null) {
            ztbVar.requestLayout();
        }
        return cod.b;
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        View view = ((rcb) this.b).b;
        if (view instanceof hn1) {
            ((hn1) view).X();
        } else {
            view.invalidate();
        }
    }

    @Override
    public final void a(String str) {
        m0b m0bVar = ((oxa) this.b).d;
        m0b.b(m0bVar).q(m0bVar.a1, str, new jxa(m0bVar, (byte) 1));
    }

    @Override
    public final void accept(Object obj) {
        ((sz5) this.b).c((n83) obj);
    }

    @Override
    public final void b(Canvas canvas) {
        k6b k6bVar = (k6b) this.b;
        canvas.save();
        canvas.translate(k6bVar.a.getX(), k6bVar.a.getY());
        k6bVar.a.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                rvc rvcVar = (rvc) obj;
                if (i == 1) {
                    rvcVar.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    rvcVar.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            case 11:
                c45 c45Var = (c45) obj;
                if (i == 1) {
                    c45Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    c45Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            default:
                ai2 ai2Var = (ai2) obj;
                if (i == 1) {
                    ai2Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    ai2Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void d(int i, int i2) {
        l4b l4bVar = (l4b) this.b;
        l4bVar.x = i;
        l4bVar.y = i2;
        i4b i4bVar = l4bVar.P;
        if (i4bVar != null) {
            i4bVar.invalidate();
        }
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLRPC.PhotoSize lambda$readParams$0;
        TLRPC.PhotoSize lambda$readParams$02;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 27:
                lambda$readParams$0 = ((TLRPC.TL_stickerSet) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$0;
            default:
                lambda$readParams$02 = ((TLRPC.TL_stickerSet_layer143) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$02;
        }
    }

    @Override
    public final void e() {
        xva xvaVar = (xva) this.b;
        float progress = 1.0f - (xvaVar.d.getProgress() * 0.143f);
        xf0 xf0Var = xvaVar.a;
        xf0Var.setScaleX(progress);
        xf0Var.setScaleY(progress);
        xvaVar.invalidate();
    }

    @Override
    public final void f(float f, Canvas canvas, RectF rectF, boolean z) {
        Path path = (Path) this.b;
        if (z) {
            return;
        }
        path.rewind();
        float pow = (float) Math.pow(f, 2.0d);
        path.addCircle((rectF.right + cm.M(7.0f)) - (cm.M(14.0f) * pow), (rectF.bottom + cm.M(7.0f)) - (cm.M(14.0f) * pow), cm.M(11.0f), Path.Direction.CW);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return e2b.j(recyclerView);
    }

    @Override
    public final void h(boolean z) {
        onb onbVar = (onb) this.b;
        if (z) {
            onbVar.p(30, false);
        }
    }

    @Override
    public final Object i(Integer num, Object obj) {
        return (CharSequence) ((vb) this.b).a((Integer) obj);
    }

    @Override
    public final RecyclerView j(View view) {
        ((ehb) this.b).getClass();
        return ((chb) view).a;
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e S;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 9:
                ((afb) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                return;
            case 13:
                chb chbVar = (chb) obj3;
                zqc zqcVar = (zqc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                Object obj4 = zqcVar.H;
                if (obj4 instanceof TL_stars.StarsTransaction) {
                    fhb.t1(chbVar.getContext(), false, 0L, chbVar.c, (TL_stars.StarsTransaction) zqcVar.H, chbVar.b);
                    return;
                } else if ((obj4 instanceof TL_wallet.walletTransaction) && (S = LaunchActivity.S()) != null) {
                    S.presentFragment(new vbd());
                    return;
                } else {
                    return;
                }
            default:
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                ((hxb) obj3).h0((zqc) obj);
                return;
        }
    }

    @Override
    public final void l(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void m(b7b b7bVar, float f, float f2) {
        yob yobVar;
        xob xobVar = (xob) this.b;
        if (!xobVar.v.y) {
            b7bVar.q = new wob(xobVar, (byte) 2);
            float sqrt = (float) Math.sqrt(Math.pow(yobVar.getHeight(), 2.0d) + Math.pow(yobVar.getWidth(), 2.0d));
            ArrayList arrayList = xobVar.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((b7b) obj).j(f, f2, sqrt, false);
            }
        }
    }

    @Override
    public final void n(long j) {
        ((dcb) this.b).f();
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        rsb rsbVar = (rsb) this.b;
        qtb qtbVar = rsbVar.a;
        tl9 tl9Var = qtbVar.S0;
        int i = qtbVar.c;
        if (tl9Var != null) {
            tl9Var.g(true);
        }
        if (qtbVar.q0()) {
            qtbVar.s.d();
        }
        if (qtbVar.K1 != null && qtbVar.F0 != null) {
            qtbVar.U1 = false;
            qtbVar.V1 = false;
            le1 le1Var = qtbVar.G0;
            if (le1Var != null) {
                le1Var.h(false);
            }
            if (j <= 800) {
                qtbVar.f(false, true);
                qtbVar.d0(false);
                qtbVar.N0.b(false, true);
                tl9 tl9Var2 = qtbVar.S0;
                if (tl9Var2 != null) {
                    tl9Var2.g(true);
                }
                try {
                    qtbVar.K1.delete();
                    qtbVar.K1 = null;
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                if (str != null) {
                    try {
                        new File(str).delete();
                        return;
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                        return;
                    }
                }
                return;
            }
            qtbVar.i0(false, true);
            aqb o = aqb.o(qtbVar.K1, str, j);
            o.J0 = qtbVar.z0;
            o.K0 = qtbVar.A0;
            o.A();
            qtbVar.f(false, true);
            qtbVar.d0(false);
            qtbVar.N0.b(false, true);
            tl9 tl9Var3 = qtbVar.S0;
            if (tl9Var3 != null) {
                tl9Var3.g(true);
            }
            if (qtbVar.E0.i()) {
                qtbVar.K1 = null;
                o.P = 1.0f;
                if (qtbVar.E0.l(o)) {
                    aqb a = aqb.a(qtbVar.E0.getLayout(), qtbVar.E0.getContent());
                    qtbVar.O1 = a;
                    wrb.a(i, a);
                    qtbVar.P1 = false;
                    int videoWidth = qtbVar.F0.getVideoWidth();
                    int videoHeight = qtbVar.F0.getVideoHeight();
                    if (videoWidth > 0 && videoHeight > 0) {
                        aqb aqbVar = qtbVar.O1;
                        aqbVar.k0 = videoWidth;
                        aqbVar.l0 = videoHeight;
                        aqbVar.z();
                    }
                }
                qtbVar.m0(true);
                return;
            }
            qtbVar.O1 = o;
            wrb.a(i, o);
            qtbVar.P1 = false;
            int videoWidth2 = qtbVar.F0.getVideoWidth();
            int videoHeight2 = qtbVar.F0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                aqb aqbVar2 = qtbVar.O1;
                aqbVar2.k0 = videoWidth2;
                aqbVar2.l0 = videoHeight2;
                aqbVar2.z();
            }
            qtbVar.K(new psb(rsbVar, (byte) 3), 0L);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 15:
                l81 l81Var = (l81) obj2;
                iwb iwbVar = (iwb) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < iwbVar.a.size(); i++) {
                    hwb hwbVar = (hwb) iwbVar.a.get(i);
                    ?? obj3 = new Object();
                    obj3.a = hwbVar.a;
                    obj3.b = hwbVar.d;
                    obj3.c = hwbVar.e;
                    obj3.d = hwbVar.b;
                    obj3.e = hwbVar.c;
                    arrayList.add(obj3);
                }
                l81Var.a(arrayList);
                return;
            default:
                dlb dlbVar = (dlb) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    pj4.b("objimg: no objects");
                    return;
                }
                int i2 = ((px5) list.get(0)).c;
                String[] strArr = bhf.a;
                String str = null;
                if (strArr == null) {
                    strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                    bhf.a = strArr;
                }
                if (i2 >= 0 && i2 < strArr.length) {
                    str = strArr[i2];
                }
                dlbVar.g0 = str;
                StringBuilder sb = new StringBuilder("objimg: detected #");
                sb.append(((px5) list.get(0)).c);
                sb.append(" ");
                sb.append(dlbVar.g0);
                sb.append(" ");
                le9.s(((px5) list.get(0)).a, sb);
                m14.g(dlbVar.g0);
                return;
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                nmb nmbVar = (nmb) obj;
                nmbVar.e.presentFragment(new StickersActivity(nmbVar.d ? 1 : 0, null));
                eeVar.dismiss();
                return;
            default:
                cm.w1((omb) obj);
                eeVar.dismiss();
                return;
        }
    }

    @Override
    public final void s(RecyclerView recyclerView) {
        le9.b(recyclerView);
    }

    @Override
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int s;
        ug7 ug7Var;
        bi9 x;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                p0b p0bVar = (p0b) obj;
                ImageReceiver imageReceiver2 = p0bVar.d;
                ImageReceiver imageReceiver3 = p0bVar.c;
                if (z && !z2 && (ug7Var = p0bVar.n) != null && ug7Var.x2() && imageReceiver3.m() != null) {
                    if (imageReceiver2.m() != null) {
                        imageReceiver2.m().recycle();
                    }
                    imageReceiver2.e0(Utilities.D(imageReceiver3.m(), false));
                }
                if (z && !z2 && p0bVar.A0 && imageReceiver3.m() != null) {
                    int J0 = cm.J0(imageReceiver3.m());
                    p0bVar.a = J0;
                    CheckBoxBase checkBoxBase = p0bVar.V;
                    if (checkBoxBase != null && checkBoxBase.x != (s = j6c.s(J0, j6c.p1(0.25f, -1)))) {
                        checkBoxBase.x = s;
                        checkBoxBase.b();
                        return;
                    }
                    return;
                }
                return;
            default:
                olb olbVar = (olb) obj;
                if (z && !z2 && (x = imageReceiver.x()) != null) {
                    olbVar.q(x);
                    return;
                }
                return;
        }
    }

    private final void r(ImageReceiver imageReceiver) {
    }

    private final void t(ImageReceiver imageReceiver) {
    }

    private final void o(int i, Drawable drawable) {
    }

    private final void q(int i, Drawable drawable) {
    }

    @Override
    public final void z0(float f, int i) {
    }
}
