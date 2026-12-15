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
public final class ppa implements am7, au5, s6d, wmc, q15, r03, qb4, anc, tb8, vg0, OnSuccessListener, vd, mmb, kza, CameraController.VideoTakeCallback, yz7, ew2, Vector.TLDeserializer, iua {
    public final byte a;
    public final Object b;

    public ppa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(String str) {
        tsa tsaVar = ((rpa) this.b).d;
        tsa.b(tsaVar).q(tsaVar.m1, str, new kpa(tsaVar, (byte) 1));
    }

    @Override
    public final void accept(Object obj) {
        ((yu5) this.b).c((k73) obj);
    }

    @Override
    public final void b(Canvas canvas) {
        oya oyaVar = (oya) this.b;
        canvas.save();
        canvas.translate(oyaVar.a.getX(), oyaVar.a.getY());
        oyaVar.a.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                vmc vmcVar = (vmc) obj;
                if (i == 1) {
                    vmcVar.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    vmcVar.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            case 9:
                b05 b05Var = (b05) obj;
                if (i == 1) {
                    b05Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    b05Var.a(Boolean.FALSE, null);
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
        return kua.j(recyclerView);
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
    public final void e(fza fzaVar, float f, float f2) {
        ghb ghbVar;
        fhb fhbVar = (fhb) this.b;
        if (!fhbVar.v.y) {
            fzaVar.q = new ehb(fhbVar, (byte) 2);
            float sqrt = (float) Math.sqrt(Math.pow(ghbVar.getHeight(), 2.0d) + Math.pow(ghbVar.getWidth(), 2.0d));
            ArrayList arrayList = fhbVar.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((fza) obj).j(f, f2, sqrt, false);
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
        ((l9b) this.b).getClass();
        return ((j9b) view).a;
    }

    @Override
    public final void i(int i, int i2) {
        pwa pwaVar = (pwa) this.b;
        pwaVar.x = i;
        pwaVar.y = i2;
        mwa mwaVar = pwaVar.M;
        if (mwaVar != null) {
            mwaVar.invalidate();
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e S;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                ((g7b) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                return;
            case 11:
                j9b j9bVar = (j9b) obj3;
                kic kicVar = (kic) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                Object obj4 = kicVar.H;
                if (obj4 instanceof TL_stars.StarsTransaction) {
                    m9b.m1(j9bVar.getContext(), false, 0L, j9bVar.c, (TL_stars.StarsTransaction) kicVar.H, j9bVar.b);
                    return;
                } else if ((obj4 instanceof TL_wallet.walletTransaction) && (S = LaunchActivity.S()) != null) {
                    S.presentFragment(new m1d());
                    return;
                } else {
                    return;
                }
            default:
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                ((ipb) obj3).b0((kic) obj);
                return;
        }
    }

    @Override
    public final void m(long j) {
        ((i4b) this.b).f();
    }

    @Override
    public final void o(de deVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 16:
                ueb uebVar = (ueb) obj;
                uebVar.e.presentFragment(new StickersActivity(uebVar.d ? 1 : 0, null));
                deVar.dismiss();
                return;
            case 17:
                bm.w1((web) obj);
                deVar.dismiss();
                return;
            case 28:
                ThemeActivity themeActivity = ((qyb) obj).a;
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
                    fyb O0 = gyb.O0("Blue");
                    fyb A0 = gyb.A0();
                    SparseArray sparseArray = O0.b0;
                    byte b2 = gyb.n;
                    eyb eybVar = (eyb) sparseArray.get(b2);
                    if (eybVar != null) {
                        byb bybVar = new byb();
                        bybVar.c = "d";
                        bybVar.a = "Blue_99_wp.jpg";
                        bybVar.b = "Blue_99_wp.jpg";
                        eybVar.y = bybVar;
                        O0.v(bybVar);
                    }
                    if (O0 != A0) {
                        O0.u(b2);
                        gyb.x1(O0, true, false, true, false, false);
                        themeActivity.c.I1(O0, null);
                        themeActivity.c.D0(0);
                        return;
                    } else if (O0.Z != b2) {
                        if (themeActivity.f == 1) {
                            z = true;
                        }
                        gyb.J1(A0, z, b2, null);
                        themeActivity.a.g(themeActivity.v0);
                        return;
                    } else {
                        gyb.s1(true);
                        return;
                    }
                }
                return;
            default:
                a1c a1cVar = ((e0c) obj).a;
                fyb fybVar = a1cVar.g0;
                gyb.h0(fybVar, a1cVar.w, true);
                gyb.o();
                gyb.r1(false, false);
                uv7.e().k(276, fybVar, Boolean.valueOf(a1cVar.h0), null, -1);
                a1cVar.finishFragment();
                return;
        }
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        zkb zkbVar = (zkb) this.b;
        zlb zlbVar = zkbVar.a;
        ye9 ye9Var = zlbVar.P0;
        int i = zlbVar.c;
        if (ye9Var != null) {
            ye9Var.g(true);
        }
        if (zlbVar.q0()) {
            zlbVar.s.d();
        }
        if (zlbVar.H1 != null && zlbVar.C0 != null) {
            zlbVar.R1 = false;
            zlbVar.S1 = false;
            ud1 ud1Var = zlbVar.D0;
            if (ud1Var != null) {
                ud1Var.h(false);
            }
            if (j <= 800) {
                zlbVar.f(false, true);
                zlbVar.d0(false);
                zlbVar.K0.b(false, true);
                ye9 ye9Var2 = zlbVar.P0;
                if (ye9Var2 != null) {
                    ye9Var2.g(true);
                }
                try {
                    zlbVar.H1.delete();
                    zlbVar.H1 = null;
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
            zlbVar.i0(false, true);
            iib o = iib.o(zlbVar.H1, str, j);
            o.J0 = zlbVar.w0;
            o.K0 = zlbVar.x0;
            o.A();
            zlbVar.f(false, true);
            zlbVar.d0(false);
            zlbVar.K0.b(false, true);
            ye9 ye9Var3 = zlbVar.P0;
            if (ye9Var3 != null) {
                ye9Var3.g(true);
            }
            if (zlbVar.B0.i()) {
                zlbVar.H1 = null;
                o.P = 1.0f;
                if (zlbVar.B0.l(o)) {
                    iib a = iib.a(zlbVar.B0.getLayout(), zlbVar.B0.getContent());
                    zlbVar.L1 = a;
                    fkb.a(i, a);
                    zlbVar.M1 = false;
                    int videoWidth = zlbVar.C0.getVideoWidth();
                    int videoHeight = zlbVar.C0.getVideoHeight();
                    if (videoWidth > 0 && videoHeight > 0) {
                        iib iibVar = zlbVar.L1;
                        iibVar.k0 = videoWidth;
                        iibVar.l0 = videoHeight;
                        iibVar.z();
                    }
                }
                zlbVar.m0(true);
                return;
            }
            zlbVar.L1 = o;
            fkb.a(i, o);
            zlbVar.M1 = false;
            int videoWidth2 = zlbVar.C0.getVideoWidth();
            int videoHeight2 = zlbVar.C0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                iib iibVar2 = zlbVar.L1;
                iibVar2.k0 = videoWidth2;
                iibVar2.l0 = videoHeight2;
                iibVar2.z();
            }
            zlbVar.K(new xkb(zkbVar, (byte) 3), 0L);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                u71 u71Var = (u71) obj2;
                iob iobVar = (iob) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < iobVar.a.size(); i++) {
                    hob hobVar = (hob) iobVar.a.get(i);
                    ?? obj3 = new Object();
                    obj3.a = hobVar.a;
                    obj3.b = hobVar.d;
                    obj3.c = hobVar.e;
                    obj3.d = hobVar.b;
                    obj3.e = hobVar.c;
                    arrayList.add(obj3);
                }
                u71Var.a(arrayList);
                return;
            default:
                ldb ldbVar = (ldb) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    cg4.b("objimg: no objects");
                    return;
                }
                int i2 = ((us5) list.get(0)).c;
                String[] strArr = g6f.a;
                String str = null;
                if (strArr == null) {
                    strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                    g6f.a = strArr;
                }
                if (i2 >= 0 && i2 < strArr.length) {
                    str = strArr[i2];
                }
                ldbVar.d0 = str;
                StringBuilder sb = new StringBuilder("objimg: detected #");
                sb.append(((us5) list.get(0)).c);
                sb.append(" ");
                sb.append(ldbVar.d0);
                sb.append(" ");
                ss9.r(((us5) list.get(0)).a, sb);
                ry3.g(ldbVar.d0);
                return;
        }
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void r(RecyclerView recyclerView) {
        ss9.d(recyclerView);
    }

    @Override
    public final rdd r1(View view, rdd rddVar) {
        int a;
        smb smbVar = (smb) this.b;
        int i = 0;
        xw5 I0 = bm.I0(rddVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) smbVar.w.getLayoutParams();
        if (!smbVar.c) {
            i = rddVar.d();
        }
        marginLayoutParams.topMargin = i;
        if (smbVar.c) {
            a = rddVar.a.f(2).d;
        } else {
            a = rddVar.a();
        }
        marginLayoutParams.bottomMargin = a;
        marginLayoutParams.leftMargin = I0.a;
        marginLayoutParams.rightMargin = I0.c;
        gmb gmbVar = smbVar.s;
        if (gmbVar != null) {
            gmbVar.requestLayout();
        }
        hmb hmbVar = smbVar.w;
        if (hmbVar != null) {
            hmbVar.requestLayout();
        }
        return rdd.b;
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int s;
        db7 db7Var;
        gb9 y;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                wsa wsaVar = (wsa) obj;
                ImageReceiver imageReceiver2 = wsaVar.d;
                ImageReceiver imageReceiver3 = wsaVar.c;
                if (z && !z2 && (db7Var = wsaVar.n) != null && db7Var.u2() && imageReceiver3.n() != null) {
                    if (imageReceiver2.n() != null) {
                        imageReceiver2.n().recycle();
                    }
                    imageReceiver2.f0(Utilities.D(imageReceiver3.n(), false));
                }
                if (z && !z2 && wsaVar.x0 && imageReceiver3.n() != null) {
                    int J0 = bm.J0(imageReceiver3.n());
                    wsaVar.a = J0;
                    CheckBoxBase checkBoxBase = wsaVar.Q;
                    if (checkBoxBase != null && checkBoxBase.x != (s = gyb.s(J0, gyb.p1(0.25f, -1)))) {
                        checkBoxBase.x = s;
                        checkBoxBase.b();
                        return;
                    }
                    return;
                }
                return;
            default:
                wdb wdbVar = (wdb) obj;
                if (z && !z2 && (y = imageReceiver.y()) != null) {
                    wdbVar.q(y);
                    return;
                }
                return;
        }
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        View view = ((x4b) this.b).b;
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
