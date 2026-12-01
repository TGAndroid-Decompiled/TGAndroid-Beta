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
public final class ioa implements nq5, f1d, phc, my4, ez2, y94, thc, k78, xf0, OnSuccessListener, ed, ihb, qua, CameraController.VideoTakeCallback, vv7, ru2, Vector.TLDeserializer, vpa {
    public final byte a;
    public final Object b;

    public ioa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void B0(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void a(Canvas canvas) {
        vta vtaVar = (vta) this.b;
        canvas.save();
        canvas.translate(vtaVar.a.getX(), vtaVar.a.getY());
        vtaVar.a.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void accept(Object obj) {
        ((lr5) this.b).c((v53) obj);
    }

    @Override
    public final float b(RecyclerView recyclerView) {
        return xpa.j(recyclerView);
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int v;
        z77 z77Var;
        t69 y;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                joa joaVar = (joa) obj;
                ImageReceiver imageReceiver2 = joaVar.d;
                ImageReceiver imageReceiver3 = joaVar.c;
                if (z && !z2 && (z77Var = joaVar.n) != null && z77Var.t2() && imageReceiver3.n() != null) {
                    if (imageReceiver2.n() != null) {
                        imageReceiver2.n().recycle();
                    }
                    imageReceiver2.f0(Utilities.D(imageReceiver3.n(), false));
                }
                if (z && !z2 && joaVar.x0 && imageReceiver3.n() != null) {
                    int J0 = gl.J0(imageReceiver3.n());
                    joaVar.a = J0;
                    CheckBoxBase checkBoxBase = joaVar.Q;
                    if (checkBoxBase != null && checkBoxBase.x != (v = etb.v(J0, etb.p1(0.25f, -1)))) {
                        checkBoxBase.x = v;
                        checkBoxBase.b();
                        return;
                    }
                    return;
                }
                return;
            default:
                x8b x8bVar = (x8b) obj;
                if (z && !z2 && (y = imageReceiver.y()) != null) {
                    x8bVar.q(y);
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
                ohc ohcVar = (ohc) obj;
                if (i == 1) {
                    ohcVar.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    ohcVar.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            case 8:
                wx4 wx4Var = (wx4) obj;
                if (i == 1) {
                    wx4Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    wx4Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            default:
                tf2 tf2Var = (tf2) obj;
                if (i == 1) {
                    tf2Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    tf2Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void d(mua muaVar, float f, float f2) {
        hcb hcbVar;
        gcb gcbVar = (gcb) this.b;
        if (!gcbVar.v.y) {
            muaVar.q = new fcb(gcbVar, (byte) 2);
            float sqrt = (float) Math.sqrt(Math.pow(hcbVar.getHeight(), 2.0d) + Math.pow(hcbVar.getWidth(), 2.0d));
            ArrayList arrayList = gcbVar.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((mua) obj).k(f, f2, sqrt, false);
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
        wra wraVar = (wra) this.b;
        wraVar.x = i;
        wraVar.y = i2;
        iv8 iv8Var = wraVar.M;
        if (iv8Var != null) {
            iv8Var.invalidate();
        }
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e S;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 6:
                ((j2b) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                return;
            case 10:
                j4b j4bVar = (j4b) obj3;
                hdc hdcVar = (hdc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                Object obj4 = hdcVar.H;
                if (obj4 instanceof TL_stars.StarsTransaction) {
                    m4b.l1(j4bVar.getContext(), false, 0L, j4bVar.c, (TL_stars.StarsTransaction) hdcVar.H, j4bVar.b);
                    return;
                } else if ((obj4 instanceof TL_wallet.walletTransaction) && (S = LaunchActivity.S()) != null) {
                    S.presentFragment(new dwc());
                    return;
                } else {
                    return;
                }
            case 23:
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                ((ekb) obj3).a0((hdc) obj);
                return;
            default:
                Integer num3 = (Integer) number;
                Float f5 = (Float) serializable;
                Float f6 = (Float) serializable2;
                ((ayb) obj3).a0((hdc) obj, (View) obj2);
                return;
        }
    }

    @Override
    public final Object g(Integer num, Object obj) {
        return (CharSequence) ((rb) this.b).a((Integer) obj);
    }

    @Override
    public final void h(float f, Canvas canvas, RectF rectF, boolean z) {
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
    public final RecyclerView i(View view) {
        ((l4b) this.b).getClass();
        return ((j4b) view).a;
    }

    @Override
    public final void k(long j) {
        ((lza) this.b).f();
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        vfb vfbVar = (vfb) this.b;
        vgb vgbVar = vfbVar.a;
        ma9 ma9Var = vgbVar.P0;
        int i = vgbVar.c;
        if (ma9Var != null) {
            ma9Var.g(true);
        }
        if (vgbVar.q0()) {
            vgbVar.s.d();
        }
        if (vgbVar.H1 != null && vgbVar.C0 != null) {
            vgbVar.R1 = false;
            vgbVar.S1 = false;
            uc1 uc1Var = vgbVar.D0;
            if (uc1Var != null) {
                uc1Var.g(false);
            }
            if (j <= 800) {
                vgbVar.f(false, true);
                vgbVar.d0(false);
                vgbVar.K0.b(false, true);
                ma9 ma9Var2 = vgbVar.P0;
                if (ma9Var2 != null) {
                    ma9Var2.g(true);
                }
                try {
                    vgbVar.H1.delete();
                    vgbVar.H1 = null;
                } catch (Exception e) {
                    zd4.g(e, true);
                }
                if (str != null) {
                    try {
                        new File(str).delete();
                        return;
                    } catch (Exception e2) {
                        zd4.g(e2, true);
                        return;
                    }
                }
                return;
            }
            vgbVar.i0(false, true);
            ddb o = ddb.o(vgbVar.H1, str, j);
            o.J0 = vgbVar.w0;
            o.K0 = vgbVar.x0;
            o.A();
            vgbVar.f(false, true);
            vgbVar.d0(false);
            vgbVar.K0.b(false, true);
            ma9 ma9Var3 = vgbVar.P0;
            if (ma9Var3 != null) {
                ma9Var3.g(true);
            }
            if (vgbVar.B0.i()) {
                vgbVar.H1 = null;
                o.P = 1.0f;
                if (vgbVar.B0.l(o)) {
                    ddb a = ddb.a(vgbVar.B0.getLayout(), vgbVar.B0.getContent());
                    vgbVar.L1 = a;
                    bfb.a(i, a);
                    vgbVar.M1 = false;
                    int videoWidth = vgbVar.C0.getVideoWidth();
                    int videoHeight = vgbVar.C0.getVideoHeight();
                    if (videoWidth > 0 && videoHeight > 0) {
                        ddb ddbVar = vgbVar.L1;
                        ddbVar.k0 = videoWidth;
                        ddbVar.l0 = videoHeight;
                        ddbVar.z();
                    }
                }
                vgbVar.m0(true);
                return;
            }
            vgbVar.L1 = o;
            bfb.a(i, o);
            vgbVar.M1 = false;
            int videoWidth2 = vgbVar.C0.getVideoWidth();
            int videoHeight2 = vgbVar.C0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                ddb ddbVar2 = vgbVar.L1;
                ddbVar2.k0 = videoWidth2;
                ddbVar2.l0 = videoHeight2;
                ddbVar2.z();
            }
            vgbVar.K(new tfb(vfbVar, (byte) 3), 0L);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 12:
                u61 u61Var = (u61) obj2;
                fjb fjbVar = (fjb) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < fjbVar.a.size(); i++) {
                    ejb ejbVar = (ejb) fjbVar.a.get(i);
                    ?? obj3 = new Object();
                    obj3.a = ejbVar.a;
                    obj3.b = ejbVar.d;
                    obj3.c = ejbVar.e;
                    obj3.d = ejbVar.b;
                    obj3.e = ejbVar.c;
                    arrayList.add(obj3);
                }
                u61Var.a(arrayList);
                return;
            default:
                m8b m8bVar = (m8b) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    zd4.b("objimg: no objects");
                    return;
                }
                int i2 = ((hp5) list.get(0)).c;
                String[] strArr = p0f.a;
                String str = null;
                if (strArr == null) {
                    strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                    p0f.a = strArr;
                }
                if (i2 >= 0 && i2 < strArr.length) {
                    str = strArr[i2];
                }
                m8bVar.d0 = str;
                StringBuilder sb = new StringBuilder("objimg: detected #");
                sb.append(((hp5) list.get(0)).c);
                sb.append(" ");
                sb.append(m8bVar.d0);
                sb.append(" ");
                nm9.r(((hp5) list.get(0)).a, sb);
                yw3.g(m8bVar.d0);
                return;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView) {
        nm9.d(recyclerView);
    }

    @Override
    public final f8d q0(View view, f8d f8dVar) {
        int a;
        ohb ohbVar = (ohb) this.b;
        int i = 0;
        kt5 I0 = gl.I0(f8dVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ohbVar.w.getLayoutParams();
        if (!ohbVar.c) {
            i = f8dVar.d();
        }
        marginLayoutParams.topMargin = i;
        if (ohbVar.c) {
            a = f8dVar.a.f(2).d;
        } else {
            a = f8dVar.a();
        }
        marginLayoutParams.bottomMargin = a;
        marginLayoutParams.leftMargin = I0.a;
        marginLayoutParams.rightMargin = I0.c;
        chb chbVar = ohbVar.s;
        if (chbVar != null) {
            chbVar.requestLayout();
        }
        dhb dhbVar = ohbVar.w;
        if (dhbVar != null) {
            dhbVar.requestLayout();
        }
        return f8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        int i2;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 15:
                w9b w9bVar = (w9b) obj;
                w9bVar.e.presentFragment(new StickersActivity(w9bVar.d ? 1 : 0, null));
                hdVar.dismiss();
                return;
            case 16:
                gl.u1((x9b) obj);
                hdVar.dismiss();
                return;
            case 27:
                ThemeActivity themeActivity = ((otb) obj).a;
                if (gl.P1()) {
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
                    dtb O0 = etb.O0("Blue");
                    dtb B0 = etb.B0();
                    SparseArray sparseArray = O0.b0;
                    byte b2 = etb.n;
                    ctb ctbVar = (ctb) sparseArray.get(b2);
                    if (ctbVar != null) {
                        zsb zsbVar = new zsb();
                        zsbVar.c = "d";
                        zsbVar.a = "Blue_99_wp.jpg";
                        zsbVar.b = "Blue_99_wp.jpg";
                        ctbVar.y = zsbVar;
                        O0.v(zsbVar);
                    }
                    if (O0 != B0) {
                        O0.u(b2);
                        etb.x1(O0, true, false, true, false, false);
                        themeActivity.c.H1(O0, null);
                        themeActivity.c.C0(0);
                        return;
                    } else if (O0.Z != b2) {
                        if (themeActivity.f == 1) {
                            z = true;
                        }
                        etb.I1(B0, z, b2, null);
                        themeActivity.a.g(themeActivity.r0);
                        return;
                    } else {
                        etb.s1(true);
                        return;
                    }
                }
                return;
            default:
                uvb uvbVar = ((yub) obj).a;
                dtb dtbVar = uvbVar.g0;
                etb.j0(dtbVar, uvbVar.w, true);
                etb.o();
                etb.r1(false, false);
                or7.e().k(274, dtbVar, Boolean.valueOf(uvbVar.h0), null, -1);
                uvbVar.finishFragment();
                return;
        }
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        View view = ((zza) this.b).b;
        if (view instanceof rl1) {
            ((rl1) view).U();
        } else {
            view.invalidate();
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
    public final void D(float f, int i) {
    }
}
