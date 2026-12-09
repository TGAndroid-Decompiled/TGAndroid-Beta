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
public final class hoa implements kl7, bt5, v4d, alc, v05, h03, ab4, elc, ua8, vg0, OnSuccessListener, vd, tkb, bya, CameraController.VideoTakeCallback, gz7, uv2, Vector.TLDeserializer, ata {
    public final byte a;
    public final Object b;

    public hoa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void a(String str) {
        kra kraVar = ((joa) this.b).d;
        kra.b(kraVar).q(kraVar.m1, str, new coa(kraVar, (byte) 1));
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int v;
        pa7 pa7Var;
        ia9 y;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ora oraVar = (ora) obj;
                ImageReceiver imageReceiver2 = oraVar.d;
                ImageReceiver imageReceiver3 = oraVar.c;
                if (z && !z2 && (pa7Var = oraVar.n) != null && pa7Var.u2() && imageReceiver3.n() != null) {
                    if (imageReceiver2.n() != null) {
                        imageReceiver2.n().recycle();
                    }
                    imageReceiver2.f0(Utilities.D(imageReceiver3.n(), false));
                }
                if (z && !z2 && oraVar.x0 && imageReceiver3.n() != null) {
                    int J0 = bm.J0(imageReceiver3.n());
                    oraVar.a = J0;
                    CheckBoxBase checkBoxBase = oraVar.Q;
                    if (checkBoxBase != null && checkBoxBase.x != (v = nwb.v(J0, nwb.r1(0.25f, -1)))) {
                        checkBoxBase.x = v;
                        checkBoxBase.b();
                        return;
                    }
                    return;
                }
                return;
            default:
                hcb hcbVar = (hcb) obj;
                if (z && !z2 && (y = imageReceiver.y()) != null) {
                    hcbVar.q(y);
                    return;
                }
                return;
        }
    }

    @Override
    public final void accept(Object obj) {
        ((zt5) this.b).c((y63) obj);
    }

    @Override
    public final void b(Canvas canvas) {
        fxa fxaVar = (fxa) this.b;
        canvas.save();
        canvas.translate(fxaVar.a.getX(), fxaVar.a.getY());
        fxaVar.a.draw(canvas);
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
        path.addCircle((rectF.right + bm.M(7.0f)) - (bm.M(14.0f) * pow), (rectF.bottom + bm.M(7.0f)) - (bm.M(14.0f) * pow), bm.M(11.0f), Path.Direction.CW);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    @Override
    public final void d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                zkc zkcVar = (zkc) obj;
                if (i == 1) {
                    zkcVar.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    zkcVar.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            case 9:
                kz4 kz4Var = (kz4) obj;
                if (i == 1) {
                    kz4Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    kz4Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            default:
                pg2 pg2Var = (pg2) obj;
                if (i == 1) {
                    pg2Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    pg2Var.a(Boolean.FALSE, null);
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
            case 25:
                lambda$readParams$0 = ((TLRPC.TL_stickerSet) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$0;
            default:
                lambda$readParams$02 = ((TLRPC.TL_stickerSet_layer143) obj).lambda$readParams$0(inputSerializedData, i, z);
                return lambda$readParams$02;
        }
    }

    @Override
    public final void e(int i, int i2) {
        hva hvaVar = (hva) this.b;
        hvaVar.x = i;
        hvaVar.y = i2;
        eva evaVar = hvaVar.M;
        if (evaVar != null) {
            evaVar.invalidate();
        }
    }

    @Override
    public final float f(RecyclerView recyclerView) {
        return cta.j(recyclerView);
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        int a;
        zkb zkbVar = (zkb) this.b;
        int i = 0;
        yv5 I0 = bm.I0(sbdVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) zkbVar.w.getLayoutParams();
        if (!zkbVar.c) {
            i = sbdVar.d();
        }
        marginLayoutParams.topMargin = i;
        if (zkbVar.c) {
            a = sbdVar.a.f(2).d;
        } else {
            a = sbdVar.a();
        }
        marginLayoutParams.bottomMargin = a;
        marginLayoutParams.leftMargin = I0.a;
        marginLayoutParams.rightMargin = I0.c;
        nkb nkbVar = zkbVar.s;
        if (nkbVar != null) {
            nkbVar.requestLayout();
        }
        okb okbVar = zkbVar.w;
        if (okbVar != null) {
            okbVar.requestLayout();
        }
        return sbd.b;
    }

    @Override
    public final Object g(Integer num, Object obj) {
        return (CharSequence) ((vb) this.b).a((Integer) obj);
    }

    @Override
    public final RecyclerView h(View view) {
        ((x7b) this.b).getClass();
        return ((v7b) view).a;
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e S;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                ((s5b) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                return;
            case 11:
                v7b v7bVar = (v7b) obj3;
                sgc sgcVar = (sgc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                Object obj4 = sgcVar.H;
                if (obj4 instanceof TL_stars.StarsTransaction) {
                    y7b.l1(v7bVar.getContext(), false, 0L, v7bVar.c, (TL_stars.StarsTransaction) sgcVar.H, v7bVar.b);
                    return;
                } else if ((obj4 instanceof TL_wallet.walletTransaction) && (S = LaunchActivity.S()) != null) {
                    S.presentFragment(new ozc());
                    return;
                } else {
                    return;
                }
            default:
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                ((onb) obj3).a0((sgc) obj);
                return;
        }
    }

    @Override
    public final void j(wxa wxaVar, float f, float f2) {
        tfb tfbVar;
        sfb sfbVar = (sfb) this.b;
        if (!sfbVar.v.y) {
            wxaVar.q = new rfb(sfbVar, (byte) 2);
            float sqrt = (float) Math.sqrt(Math.pow(tfbVar.getHeight(), 2.0d) + Math.pow(tfbVar.getWidth(), 2.0d));
            ArrayList arrayList = sfbVar.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((wxa) obj).j(f, f2, sqrt, false);
            }
        }
    }

    @Override
    public final void k(long j) {
        ((v2b) this.b).f();
    }

    @Override
    public final void m(de deVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 16:
                hdb hdbVar = (hdb) obj;
                hdbVar.e.presentFragment(new StickersActivity(hdbVar.d ? 1 : 0, null));
                deVar.dismiss();
                return;
            case 17:
                bm.w1((idb) obj);
                deVar.dismiss();
                return;
            case 28:
                ThemeActivity themeActivity = ((xwb) obj).a;
                if (bm.R1()) {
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
                    mwb P0 = nwb.P0("Blue");
                    mwb C0 = nwb.C0();
                    SparseArray sparseArray = P0.b0;
                    byte b2 = nwb.n;
                    lwb lwbVar = (lwb) sparseArray.get(b2);
                    if (lwbVar != null) {
                        hwb hwbVar = new hwb();
                        hwbVar.c = "d";
                        hwbVar.a = "Blue_99_wp.jpg";
                        hwbVar.b = "Blue_99_wp.jpg";
                        lwbVar.y = hwbVar;
                        P0.v(hwbVar);
                    }
                    if (P0 != C0) {
                        P0.u(b2);
                        nwb.z1(P0, true, false, true, false, false);
                        themeActivity.c.I1(P0, null);
                        themeActivity.c.C0(0);
                        return;
                    } else if (P0.Z != b2) {
                        if (themeActivity.f == 1) {
                            z = true;
                        }
                        nwb.K1(C0, z, b2, null);
                        themeActivity.a.g(themeActivity.r0);
                        return;
                    } else {
                        nwb.u1(true);
                        return;
                    }
                }
                return;
            default:
                dzb dzbVar = ((hyb) obj).a;
                mwb mwbVar = dzbVar.g0;
                nwb.j0(mwbVar, dzbVar.w, true);
                nwb.o();
                nwb.t1(false, false);
                dv7.e().k(276, mwbVar, Boolean.valueOf(dzbVar.h0), null, -1);
                dzbVar.finishFragment();
                return;
        }
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        gjb gjbVar = (gjb) this.b;
        gkb gkbVar = gjbVar.a;
        zd9 zd9Var = gkbVar.P0;
        int i = gkbVar.c;
        if (zd9Var != null) {
            zd9Var.g(true);
        }
        if (gkbVar.q0()) {
            gkbVar.s.d();
        }
        if (gkbVar.H1 != null && gkbVar.C0 != null) {
            gkbVar.R1 = false;
            gkbVar.S1 = false;
            rd1 rd1Var = gkbVar.D0;
            if (rd1Var != null) {
                rd1Var.g(false);
            }
            if (j <= 800) {
                gkbVar.f(false, true);
                gkbVar.d0(false);
                gkbVar.K0.b(false, true);
                zd9 zd9Var2 = gkbVar.P0;
                if (zd9Var2 != null) {
                    zd9Var2.g(true);
                }
                try {
                    gkbVar.H1.delete();
                    gkbVar.H1 = null;
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                if (str != null) {
                    try {
                        new File(str).delete();
                        return;
                    } catch (Exception e2) {
                        mf4.g(e2, true);
                        return;
                    }
                }
                return;
            }
            gkbVar.i0(false, true);
            pgb o = pgb.o(gkbVar.H1, str, j);
            o.J0 = gkbVar.w0;
            o.K0 = gkbVar.x0;
            o.A();
            gkbVar.f(false, true);
            gkbVar.d0(false);
            gkbVar.K0.b(false, true);
            zd9 zd9Var3 = gkbVar.P0;
            if (zd9Var3 != null) {
                zd9Var3.g(true);
            }
            if (gkbVar.B0.i()) {
                gkbVar.H1 = null;
                o.P = 1.0f;
                if (gkbVar.B0.l(o)) {
                    pgb a = pgb.a(gkbVar.B0.getLayout(), gkbVar.B0.getContent());
                    gkbVar.L1 = a;
                    mib.a(i, a);
                    gkbVar.M1 = false;
                    int videoWidth = gkbVar.C0.getVideoWidth();
                    int videoHeight = gkbVar.C0.getVideoHeight();
                    if (videoWidth > 0 && videoHeight > 0) {
                        pgb pgbVar = gkbVar.L1;
                        pgbVar.k0 = videoWidth;
                        pgbVar.l0 = videoHeight;
                        pgbVar.z();
                    }
                }
                gkbVar.m0(true);
                return;
            }
            gkbVar.L1 = o;
            mib.a(i, o);
            gkbVar.M1 = false;
            int videoWidth2 = gkbVar.C0.getVideoWidth();
            int videoHeight2 = gkbVar.C0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                pgb pgbVar2 = gkbVar.L1;
                pgbVar2.k0 = videoWidth2;
                pgbVar2.l0 = videoHeight2;
                pgbVar2.z();
            }
            gkbVar.K(new ejb(gjbVar, (byte) 3), 0L);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                r71 r71Var = (r71) obj2;
                pmb pmbVar = (pmb) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < pmbVar.a.size(); i++) {
                    omb ombVar = (omb) pmbVar.a.get(i);
                    ?? obj3 = new Object();
                    obj3.a = ombVar.a;
                    obj3.b = ombVar.d;
                    obj3.c = ombVar.e;
                    obj3.d = ombVar.b;
                    obj3.e = ombVar.c;
                    arrayList.add(obj3);
                }
                r71Var.a(arrayList);
                return;
            default:
                wbb wbbVar = (wbb) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    mf4.b("objimg: no objects");
                    return;
                }
                int i2 = ((vr5) list.get(0)).c;
                String[] strArr = h4f.a;
                String str = null;
                if (strArr == null) {
                    strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                    h4f.a = strArr;
                }
                if (i2 >= 0 && i2 < strArr.length) {
                    str = strArr[i2];
                }
                wbbVar.d0 = str;
                StringBuilder sb = new StringBuilder("objimg: detected #");
                sb.append(((vr5) list.get(0)).c);
                sb.append(" ");
                sb.append(wbbVar.d0);
                sb.append(" ");
                op9.s(((vr5) list.get(0)).a, sb);
                dy3.g(wbbVar.d0);
                return;
        }
    }

    @Override
    public final void q(RecyclerView recyclerView) {
        op9.d(recyclerView);
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        View view = ((j3b) this.b).b;
        if (view instanceof pm1) {
            ((pm1) view).T();
        } else {
            view.invalidate();
        }
    }

    @Override
    public final void z0(int i, Drawable drawable) {
        byte b = this.a;
    }

    private final void o(ImageReceiver imageReceiver) {
    }

    private final void p(ImageReceiver imageReceiver) {
    }

    private final void l(int i, Drawable drawable) {
    }

    private final void n(int i, Drawable drawable) {
    }

    @Override
    public final void D(float f, int i) {
    }
}
