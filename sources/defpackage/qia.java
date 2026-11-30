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
public final class qia implements pg7, no5, jyc, afc, vw4, jy2, b94, efc, y48, nf0, OnSuccessListener, ed, web, dsa, CameraController.VideoTakeCallback, it7, xt2, Vector.TLDeserializer, gna {
    public final byte a;
    public final Object b;

    public qia(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        int a;
        cfb cfbVar = (cfb) this.b;
        int i = 0;
        lr5 I0 = gl.I0(i5dVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cfbVar.w.getLayoutParams();
        if (!cfbVar.c) {
            i = i5dVar.d();
        }
        marginLayoutParams.topMargin = i;
        if (cfbVar.c) {
            a = i5dVar.a.f(2).d;
        } else {
            a = i5dVar.a();
        }
        marginLayoutParams.bottomMargin = a;
        marginLayoutParams.leftMargin = I0.a;
        marginLayoutParams.rightMargin = I0.c;
        qeb qebVar = cfbVar.s;
        if (qebVar != null) {
            qebVar.requestLayout();
        }
        reb rebVar = cfbVar.w;
        if (rebVar != null) {
            rebVar.requestLayout();
        }
        return i5d.b;
    }

    @Override
    public final void a(String str) {
        sla slaVar = ((sia) this.b).d;
        sla.b(slaVar).q(slaVar.m1, str, new lia(slaVar, (byte) 1));
    }

    @Override
    public final void accept(Object obj) {
        ((lp5) this.b).c((y43) obj);
    }

    @Override
    public final void b(Canvas canvas) {
        ira iraVar = (ira) this.b;
        canvas.save();
        canvas.translate(iraVar.a.getX(), iraVar.a.getY());
        iraVar.a.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                zec zecVar = (zec) obj;
                if (i == 1) {
                    zecVar.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    zecVar.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            case 9:
                fw4 fw4Var = (fw4) obj;
                if (i == 1) {
                    fw4Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    fw4Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            default:
                ze2 ze2Var = (ze2) obj;
                if (i == 1) {
                    ze2Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    ze2Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void d(float f, Canvas canvas, RectF rectF, boolean z) {
        Path path = (Path) this.b;
        if (z) {
            return;
        }
        path.rewind();
        float pow = (float) Math.pow(f, 2.0d);
        path.addCircle((rectF.right + gl.M(7.0f)) - (gl.M(14.0f) * pow), (rectF.bottom + gl.M(7.0f)) - (gl.M(14.0f) * pow), gl.M(11.0f), Path.Direction.CW);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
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
        jpa jpaVar = (jpa) this.b;
        jpaVar.x = i;
        jpaVar.y = i2;
        vs8 vs8Var = jpaVar.M;
        if (vs8Var != null) {
            vs8Var.invalidate();
        }
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return ina.j(recyclerView);
    }

    @Override
    public final Object h(Integer num, Object obj) {
        return (CharSequence) ((rb) this.b).a((Integer) obj);
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e S;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 7:
                ((wza) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                return;
            case 11:
                y1b y1bVar = (y1b) obj3;
                tac tacVar = (tac) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                Object obj4 = tacVar.H;
                if (obj4 instanceof TL_stars.StarsTransaction) {
                    b2b.k1(y1bVar.getContext(), false, 0L, y1bVar.c, (TL_stars.StarsTransaction) tacVar.H, y1bVar.b);
                    return;
                } else if ((obj4 instanceof TL_wallet.walletTransaction) && (S = LaunchActivity.S()) != null) {
                    S.presentFragment(new otc());
                    return;
                } else {
                    return;
                }
            default:
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                ((rhb) obj3).Y((tac) obj);
                return;
        }
    }

    @Override
    public final RecyclerView j(View view) {
        ((a2b) this.b).getClass();
        return ((y1b) view).a;
    }

    @Override
    public final void k(zra zraVar, float f, float f2) {
        u9b u9bVar;
        t9b t9bVar = (t9b) this.b;
        if (!t9bVar.v.y) {
            zraVar.q = new s9b(t9bVar, (byte) 2);
            float sqrt = (float) Math.sqrt(Math.pow(u9bVar.getHeight(), 2.0d) + Math.pow(u9bVar.getWidth(), 2.0d));
            ArrayList arrayList = t9bVar.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((zra) obj).k(f, f2, sqrt, false);
            }
        }
    }

    @Override
    public final void l(long j) {
        ((ywa) this.b).f();
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        jdb jdbVar = (jdb) this.b;
        jeb jebVar = jdbVar.a;
        c89 c89Var = jebVar.P0;
        int i = jebVar.c;
        if (c89Var != null) {
            c89Var.g(true);
        }
        if (jebVar.q0()) {
            jebVar.s.d();
        }
        if (jebVar.H1 != null && jebVar.C0 != null) {
            jebVar.R1 = false;
            jebVar.S1 = false;
            v09 v09Var = jebVar.D0;
            if (v09Var != null) {
                v09Var.f(false);
            }
            if (j <= 800) {
                jebVar.f(false, true);
                jebVar.d0(false);
                jebVar.K0.b(false, true);
                c89 c89Var2 = jebVar.P0;
                if (c89Var2 != null) {
                    c89Var2.g(true);
                }
                try {
                    jebVar.H1.delete();
                    jebVar.H1 = null;
                } catch (Exception e) {
                    yc4.g(e, true);
                }
                if (str != null) {
                    try {
                        new File(str).delete();
                        return;
                    } catch (Exception e2) {
                        yc4.g(e2, true);
                        return;
                    }
                }
                return;
            }
            jebVar.i0(false, true);
            rab o = rab.o(jebVar.H1, str, j);
            o.J0 = jebVar.w0;
            o.K0 = jebVar.x0;
            o.A();
            jebVar.f(false, true);
            jebVar.d0(false);
            jebVar.K0.b(false, true);
            c89 c89Var3 = jebVar.P0;
            if (c89Var3 != null) {
                c89Var3.g(true);
            }
            if (jebVar.B0.i()) {
                jebVar.H1 = null;
                o.P = 1.0f;
                if (jebVar.B0.l(o)) {
                    rab a = rab.a(jebVar.B0.getLayout(), jebVar.B0.getContent());
                    jebVar.L1 = a;
                    qcb.a(i, a);
                    jebVar.M1 = false;
                    int videoWidth = jebVar.C0.getVideoWidth();
                    int videoHeight = jebVar.C0.getVideoHeight();
                    if (videoWidth > 0 && videoHeight > 0) {
                        rab rabVar = jebVar.L1;
                        rabVar.k0 = videoWidth;
                        rabVar.l0 = videoHeight;
                        rabVar.z();
                    }
                }
                jebVar.m0(true);
                return;
            }
            jebVar.L1 = o;
            qcb.a(i, o);
            jebVar.M1 = false;
            int videoWidth2 = jebVar.C0.getVideoWidth();
            int videoHeight2 = jebVar.C0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                rab rabVar2 = jebVar.L1;
                rabVar2.k0 = videoWidth2;
                rabVar2.l0 = videoHeight2;
                rabVar2.z();
            }
            jebVar.K(new hdb(jdbVar, (byte) 3), 0L);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                j61 j61Var = (j61) obj2;
                sgb sgbVar = (sgb) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < sgbVar.a.size(); i++) {
                    rgb rgbVar = (rgb) sgbVar.a.get(i);
                    ?? obj3 = new Object();
                    obj3.a = rgbVar.a;
                    obj3.b = rgbVar.d;
                    obj3.c = rgbVar.e;
                    obj3.d = rgbVar.b;
                    obj3.e = rgbVar.c;
                    arrayList.add(obj3);
                }
                j61Var.a(arrayList);
                return;
            default:
                a6b a6bVar = (a6b) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    yc4.b("objimg: no objects");
                    return;
                }
                int i2 = ((hn5) list.get(0)).c;
                String[] strArr = qxe.a;
                String str = null;
                if (strArr == null) {
                    strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                    qxe.a = strArr;
                }
                if (i2 >= 0 && i2 < strArr.length) {
                    str = strArr[i2];
                }
                a6bVar.d0 = str;
                StringBuilder sb = new StringBuilder("objimg: detected #");
                sb.append(((hn5) list.get(0)).c);
                sb.append(" ");
                sb.append(a6bVar.d0);
                sb.append(" ");
                ck9.s(((hn5) list.get(0)).a, sb);
                yv3.g(a6bVar.d0);
                return;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView) {
        ck9.d(recyclerView);
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        View view = ((mxa) this.b).b;
        if (view instanceof fl1) {
            ((fl1) view).V();
        } else {
            view.invalidate();
        }
    }

    @Override
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int v;
        y57 y57Var;
        j49 y;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                vla vlaVar = (vla) obj;
                ImageReceiver imageReceiver2 = vlaVar.d;
                ImageReceiver imageReceiver3 = vlaVar.c;
                if (z && !z2 && (y57Var = vlaVar.n) != null && y57Var.t2() && imageReceiver3.n() != null) {
                    if (imageReceiver2.n() != null) {
                        imageReceiver2.n().recycle();
                    }
                    imageReceiver2.f0(Utilities.D(imageReceiver3.n(), false));
                }
                if (z && !z2 && vlaVar.x0 && imageReceiver3.n() != null) {
                    int J0 = gl.J0(imageReceiver3.n());
                    vlaVar.a = J0;
                    CheckBoxBase checkBoxBase = vlaVar.Q;
                    if (checkBoxBase != null && checkBoxBase.x != (v = pqb.v(J0, pqb.p1(0.25f, -1)))) {
                        checkBoxBase.x = v;
                        checkBoxBase.b();
                        return;
                    }
                    return;
                }
                return;
            default:
                l6b l6bVar = (l6b) obj;
                if (z && !z2 && (y = imageReceiver.y()) != null) {
                    l6bVar.q(y);
                    return;
                }
                return;
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 16:
                k7b k7bVar = (k7b) obj;
                k7bVar.e.presentFragment(new StickersActivity(k7bVar.d ? 1 : 0, null));
                hdVar.dismiss();
                return;
            case 17:
                gl.u1((l7b) obj);
                hdVar.dismiss();
                return;
            case 28:
                ThemeActivity themeActivity = ((zqb) obj).a;
                if (gl.P1()) {
                    i2 = 18;
                } else {
                    i2 = 16;
                }
                boolean C0 = themeActivity.C0(i2);
                if (themeActivity.B0(17, true)) {
                    C0 = true;
                }
                if (C0) {
                    themeActivity.a.h(ThemeActivity.k0(themeActivity), new Object());
                    themeActivity.a.h(ThemeActivity.a0(themeActivity), new Object());
                }
                if (themeActivity.c != null) {
                    oqb O0 = pqb.O0("Blue");
                    oqb B0 = pqb.B0();
                    SparseArray sparseArray = O0.b0;
                    byte b2 = pqb.n;
                    nqb nqbVar = (nqb) sparseArray.get(b2);
                    if (nqbVar != null) {
                        jqb jqbVar = new jqb();
                        jqbVar.c = "d";
                        jqbVar.a = "Blue_99_wp.jpg";
                        jqbVar.b = "Blue_99_wp.jpg";
                        nqbVar.y = jqbVar;
                        O0.v(jqbVar);
                    }
                    if (O0 != B0) {
                        O0.u(b2);
                        pqb.x1(O0, true, false, true, false, false);
                        themeActivity.c.E1(O0, null);
                        themeActivity.c.B0(0);
                        return;
                    } else if (O0.Z != b2) {
                        if (themeActivity.f == 1) {
                            z = true;
                        }
                        pqb.I1(B0, z, b2, null);
                        themeActivity.a.g(themeActivity.r0);
                        return;
                    } else {
                        pqb.s1(true);
                        return;
                    }
                }
                return;
            default:
                ftb ftbVar = ((jsb) obj).a;
                oqb oqbVar = ftbVar.g0;
                pqb.j0(oqbVar, ftbVar.w, true);
                pqb.o();
                pqb.r1(false, false);
                ep7.e().k(274, oqbVar, Boolean.valueOf(ftbVar.h0), null, -1);
                ftbVar.finishFragment();
                return;
        }
    }

    @Override
    public final void z(int i, Drawable drawable) {
        byte b = this.a;
    }

    private final void n(ImageReceiver imageReceiver) {
    }

    private final void o(ImageReceiver imageReceiver) {
    }

    private final void f(int i, Drawable drawable) {
    }

    private final void m(int i, Drawable drawable) {
    }

    @Override
    public final void v0(float f, int i) {
    }
}
