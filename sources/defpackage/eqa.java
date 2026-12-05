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
public final class eqa implements qr5, t3d, zjc, qz4, xz2, sa4, dkc, i98, lg0, OnSuccessListener, nd, ojb, wwa, CameraController.VideoTakeCallback, ux7, kv2, Vector.TLDeserializer, rra {
    public final byte a;
    public final Object b;

    public eqa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        View view = ((f2b) this.b).b;
        if (view instanceof em1) {
            ((em1) view).U();
        } else {
            view.invalidate();
        }
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        int a;
        ujb ujbVar = (ujb) this.b;
        int i = 0;
        nu5 I0 = pl.I0(tadVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ujbVar.w.getLayoutParams();
        if (!ujbVar.c) {
            i = tadVar.d();
        }
        marginLayoutParams.topMargin = i;
        if (ujbVar.c) {
            a = tadVar.a.f(2).d;
        } else {
            a = tadVar.a();
        }
        marginLayoutParams.bottomMargin = a;
        marginLayoutParams.leftMargin = I0.a;
        marginLayoutParams.rightMargin = I0.c;
        ijb ijbVar = ujbVar.s;
        if (ijbVar != null) {
            ijbVar.requestLayout();
        }
        jjb jjbVar = ujbVar.w;
        if (jjbVar != null) {
            jjbVar.requestLayout();
        }
        return tad.b;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void a(Canvas canvas) {
        bwa bwaVar = (bwa) this.b;
        canvas.save();
        canvas.translate(bwaVar.a.getX(), bwaVar.a.getY());
        bwaVar.a.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void accept(Object obj) {
        ((os5) this.b).c((o63) obj);
    }

    @Override
    public final float b(RecyclerView recyclerView) {
        return tra.j(recyclerView);
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int v;
        e97 e97Var;
        u89 y;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fqa fqaVar = (fqa) obj;
                ImageReceiver imageReceiver2 = fqaVar.d;
                ImageReceiver imageReceiver3 = fqaVar.c;
                if (z && !z2 && (e97Var = fqaVar.n) != null && e97Var.u2() && imageReceiver3.n() != null) {
                    if (imageReceiver2.n() != null) {
                        imageReceiver2.n().recycle();
                    }
                    imageReceiver2.f0(Utilities.D(imageReceiver3.n(), false));
                }
                if (z && !z2 && fqaVar.x0 && imageReceiver3.n() != null) {
                    int J0 = pl.J0(imageReceiver3.n());
                    fqaVar.a = J0;
                    CheckBoxBase checkBoxBase = fqaVar.Q;
                    if (checkBoxBase != null && checkBoxBase.x != (v = lvb.v(J0, lvb.p1(0.25f, -1)))) {
                        checkBoxBase.x = v;
                        checkBoxBase.b();
                        return;
                    }
                    return;
                }
                return;
            default:
                dbb dbbVar = (dbb) obj;
                if (z && !z2 && (y = imageReceiver.y()) != null) {
                    dbbVar.q(y);
                    return;
                }
                return;
        }
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                yjc yjcVar = (yjc) obj;
                if (i == 1) {
                    yjcVar.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    yjcVar.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            case 8:
                az4 az4Var = (az4) obj;
                if (i == 1) {
                    az4Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    az4Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            default:
                gg2 gg2Var = (gg2) obj;
                if (i == 1) {
                    gg2Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    gg2Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void d(swa swaVar, float f, float f2) {
        peb pebVar;
        oeb oebVar = (oeb) this.b;
        if (!oebVar.v.y) {
            swaVar.q = new neb(oebVar, (byte) 2);
            float sqrt = (float) Math.sqrt(Math.pow(pebVar.getHeight(), 2.0d) + Math.pow(pebVar.getWidth(), 2.0d));
            ArrayList arrayList = oebVar.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((swa) obj).k(f, f2, sqrt, false);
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
    public final void e(int i, int i2) {
        bua buaVar = (bua) this.b;
        buaVar.x = i;
        buaVar.y = i2;
        vta vtaVar = buaVar.M;
        if (vtaVar != null) {
            vtaVar.invalidate();
        }
    }

    @Override
    public final void f(float f, Canvas canvas, RectF rectF, boolean z) {
        Path path = (Path) this.b;
        if (z) {
            return;
        }
        path.rewind();
        float pow = (float) Math.pow(f, 2.0d);
        path.addCircle((rectF.right + pl.M(7.0f)) - (pl.M(14.0f) * pow), (rectF.bottom + pl.M(7.0f)) - (pl.M(14.0f) * pow), pl.M(11.0f), Path.Direction.CW);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    @Override
    public final Object g(Integer num, Object obj) {
        return (CharSequence) ((sb) this.b).a((Integer) obj);
    }

    @Override
    public final RecyclerView h(View view) {
        ((s6b) this.b).getClass();
        return ((q6b) view).a;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e S;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 6:
                ((o4b) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                return;
            case 10:
                q6b q6bVar = (q6b) obj3;
                rfc rfcVar = (rfc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                Object obj4 = rfcVar.H;
                if (obj4 instanceof TL_stars.StarsTransaction) {
                    t6b.l1(q6bVar.getContext(), false, 0L, q6bVar.c, (TL_stars.StarsTransaction) rfcVar.H, q6bVar.b);
                    return;
                } else if ((obj4 instanceof TL_wallet.walletTransaction) && (S = LaunchActivity.S()) != null) {
                    S.presentFragment(new pyc());
                    return;
                } else {
                    return;
                }
            case 23:
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                ((kmb) obj3).a0((rfc) obj);
                return;
            default:
                Integer num3 = (Integer) number;
                Float f5 = (Float) serializable;
                Float f6 = (Float) serializable2;
                ((i0c) obj3).a0((rfc) obj, (View) obj2);
                return;
        }
    }

    @Override
    public final void k(long j) {
        ((r1b) this.b).f();
    }

    @Override
    public final void n(qd qdVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 15:
                bcb bcbVar = (bcb) obj;
                bcbVar.e.presentFragment(new StickersActivity(bcbVar.d ? 1 : 0, null));
                qdVar.dismiss();
                return;
            case 16:
                pl.v1((ccb) obj);
                qdVar.dismiss();
                return;
            case 27:
                ThemeActivity themeActivity = ((vvb) obj).a;
                if (pl.Q1()) {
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
                    kvb O0 = lvb.O0("Blue");
                    kvb B0 = lvb.B0();
                    SparseArray sparseArray = O0.b0;
                    byte b2 = lvb.n;
                    jvb jvbVar = (jvb) sparseArray.get(b2);
                    if (jvbVar != null) {
                        gvb gvbVar = new gvb();
                        gvbVar.c = "d";
                        gvbVar.a = "Blue_99_wp.jpg";
                        gvbVar.b = "Blue_99_wp.jpg";
                        jvbVar.y = gvbVar;
                        O0.v(gvbVar);
                    }
                    if (O0 != B0) {
                        O0.u(b2);
                        lvb.x1(O0, true, false, true, false, false);
                        themeActivity.c.H1(O0, null);
                        themeActivity.c.C0(0);
                        return;
                    } else if (O0.Z != b2) {
                        if (themeActivity.f == 1) {
                            z = true;
                        }
                        lvb.I1(B0, z, b2, null);
                        themeActivity.a.g(themeActivity.r0);
                        return;
                    } else {
                        lvb.s1(true);
                        return;
                    }
                }
                return;
            default:
                cyb cybVar = ((gxb) obj).a;
                kvb kvbVar = cybVar.g0;
                lvb.j0(kvbVar, cybVar.w, true);
                lvb.o();
                lvb.r1(false, false);
                rt7.e().k(276, kvbVar, Boolean.valueOf(cybVar.h0), null, -1);
                cybVar.finishFragment();
                return;
        }
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        bib bibVar = (bib) this.b;
        bjb bjbVar = bibVar.a;
        lc9 lc9Var = bjbVar.P0;
        int i = bjbVar.c;
        if (lc9Var != null) {
            lc9Var.g(true);
        }
        if (bjbVar.q0()) {
            bjbVar.s.d();
        }
        if (bjbVar.H1 != null && bjbVar.C0 != null) {
            bjbVar.R1 = false;
            bjbVar.S1 = false;
            hd1 hd1Var = bjbVar.D0;
            if (hd1Var != null) {
                hd1Var.g(false);
            }
            if (j <= 800) {
                bjbVar.f(false, true);
                bjbVar.d0(false);
                bjbVar.K0.b(false, true);
                lc9 lc9Var2 = bjbVar.P0;
                if (lc9Var2 != null) {
                    lc9Var2.g(true);
                }
                try {
                    bjbVar.H1.delete();
                    bjbVar.H1 = null;
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                if (str != null) {
                    try {
                        new File(str).delete();
                        return;
                    } catch (Exception e2) {
                        ef4.g(e2, true);
                        return;
                    }
                }
                return;
            }
            bjbVar.i0(false, true);
            lfb o = lfb.o(bjbVar.H1, str, j);
            o.J0 = bjbVar.w0;
            o.K0 = bjbVar.x0;
            o.A();
            bjbVar.f(false, true);
            bjbVar.d0(false);
            bjbVar.K0.b(false, true);
            lc9 lc9Var3 = bjbVar.P0;
            if (lc9Var3 != null) {
                lc9Var3.g(true);
            }
            if (bjbVar.B0.i()) {
                bjbVar.H1 = null;
                o.P = 1.0f;
                if (bjbVar.B0.l(o)) {
                    lfb a = lfb.a(bjbVar.B0.getLayout(), bjbVar.B0.getContent());
                    bjbVar.L1 = a;
                    hhb.a(i, a);
                    bjbVar.M1 = false;
                    int videoWidth = bjbVar.C0.getVideoWidth();
                    int videoHeight = bjbVar.C0.getVideoHeight();
                    if (videoWidth > 0 && videoHeight > 0) {
                        lfb lfbVar = bjbVar.L1;
                        lfbVar.k0 = videoWidth;
                        lfbVar.l0 = videoHeight;
                        lfbVar.z();
                    }
                }
                bjbVar.m0(true);
                return;
            }
            bjbVar.L1 = o;
            hhb.a(i, o);
            bjbVar.M1 = false;
            int videoWidth2 = bjbVar.C0.getVideoWidth();
            int videoHeight2 = bjbVar.C0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                lfb lfbVar2 = bjbVar.L1;
                lfbVar2.k0 = videoWidth2;
                lfbVar2.l0 = videoHeight2;
                lfbVar2.z();
            }
            bjbVar.K(new zhb(bibVar, (byte) 3), 0L);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                h71 h71Var = (h71) obj2;
                llb llbVar = (llb) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < llbVar.a.size(); i++) {
                    klb klbVar = (klb) llbVar.a.get(i);
                    ?? obj3 = new Object();
                    obj3.a = klbVar.a;
                    obj3.b = klbVar.d;
                    obj3.c = klbVar.e;
                    obj3.d = klbVar.b;
                    obj3.e = klbVar.c;
                    arrayList.add(obj3);
                }
                h71Var.a(arrayList);
                return;
            default:
                sab sabVar = (sab) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    ef4.b("objimg: no objects");
                    return;
                }
                int i2 = ((kq5) list.get(0)).c;
                String[] strArr = g3f.a;
                String str = null;
                if (strArr == null) {
                    strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                    g3f.a = strArr;
                }
                if (i2 >= 0 && i2 < strArr.length) {
                    str = strArr[i2];
                }
                sabVar.d0 = str;
                StringBuilder sb = new StringBuilder("objimg: detected #");
                sb.append(((kq5) list.get(0)).c);
                sb.append(" ");
                sb.append(sabVar.d0);
                sb.append(" ");
                io9.r(((kq5) list.get(0)).a, sb);
                ux3.g(sabVar.d0);
                return;
        }
    }

    @Override
    public final void q(RecyclerView recyclerView) {
        io9.d(recyclerView);
    }

    @Override
    public final void z0(int i, Drawable drawable) {
        byte b = this.a;
    }

    private final void m(ImageReceiver imageReceiver) {
    }

    private final void o(ImageReceiver imageReceiver) {
    }

    private final void i(int i, Drawable drawable) {
    }

    private final void l(int i, Drawable drawable) {
    }

    @Override
    public final void J(float f, int i) {
    }
}
