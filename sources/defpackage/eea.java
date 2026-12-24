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
public final class eea implements fib, aj2, cn7, ku5, vd, z9d, wpc, x15, o03, nb4, aqc, id8, vg0, OnSuccessListener, kob, h1b, CameraController.VideoTakeCallback, l18, cw2, Vector.TLDeserializer {
    public final byte a;
    public final Object b;

    public eea(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void G(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        int a;
        qob qobVar = (qob) this.b;
        int i = 0;
        hx5 J0 = bm.J0(bhdVar, false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) qobVar.w.getLayoutParams();
        if (!qobVar.c) {
            i = bhdVar.d();
        }
        marginLayoutParams.topMargin = i;
        if (qobVar.c) {
            a = bhdVar.a.f(2).d;
        } else {
            a = bhdVar.a();
        }
        marginLayoutParams.bottomMargin = a;
        marginLayoutParams.leftMargin = J0.a;
        marginLayoutParams.rightMargin = J0.c;
        eob eobVar = qobVar.s;
        if (eobVar != null) {
            eobVar.requestLayout();
        }
        fob fobVar = qobVar.w;
        if (fobVar != null) {
            fobVar.requestLayout();
        }
        return bhd.b;
    }

    @Override
    public final void a(String str) {
        kua kuaVar = ((ora) this.b).d;
        kua.b(kuaVar).q(kuaVar.Z0, str, new ira(kuaVar, (byte) 1));
    }

    @Override
    public final void accept(Object obj) {
        ((iv5) this.b).c((f73) obj);
    }

    @Override
    public final void b(Canvas canvas) {
        m0b m0bVar = (m0b) this.b;
        canvas.save();
        canvas.translate(m0bVar.a.getX(), m0bVar.a.getY());
        m0bVar.a.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                vpc vpcVar = (vpc) obj;
                if (i == 1) {
                    vpcVar.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    vpcVar.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            case 13:
                f05 f05Var = (f05) obj;
                if (i == 1) {
                    f05Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    f05Var.a(Boolean.FALSE, null);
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
    public final void d() {
        wpa wpaVar = (wpa) this.b;
        float progress = 1.0f - (wpaVar.d.getProgress() * 0.143f);
        mf0 mf0Var = wpaVar.a;
        mf0Var.setScaleX(progress);
        mf0Var.setScaleY(progress);
        wpaVar.invalidate();
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLRPC.PhotoSize lambda$readParams$0;
        lambda$readParams$0 = ((TLRPC.TL_stickerSet) this.b).lambda$readParams$0(inputSerializedData, i, z);
        return lambda$readParams$0;
    }

    @Override
    public final void e(int i, int i2) {
        oya oyaVar = (oya) this.b;
        oyaVar.x = i;
        oyaVar.y = i2;
        lya lyaVar = oyaVar.M;
        if (lyaVar != null) {
            lyaVar.invalidate();
        }
    }

    @Override
    public final void f(d1b d1bVar, float f, float f2) {
        ajb ajbVar;
        zib zibVar = (zib) this.b;
        if (!zibVar.v.y) {
            d1bVar.q = new yib(zibVar, (byte) 2);
            float sqrt = (float) Math.sqrt(Math.pow(ajbVar.getHeight(), 2.0d) + Math.pow(ajbVar.getWidth(), 2.0d));
            ArrayList arrayList = zibVar.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((d1b) obj).j(f, f2, sqrt, false);
            }
        }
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
    public final void h(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                vea veaVar = (vea) obj;
                if (veaVar != null) {
                    veaVar.c();
                    return;
                }
                return;
            default:
                rhb rhbVar = (rhb) obj;
                if (z) {
                    rhbVar.p(30, false);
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
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e T;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 11:
                ((a9b) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                return;
            case 15:
                cbb cbbVar = (cbb) obj3;
                ykc ykcVar = (ykc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                Object obj4 = ykcVar.H;
                if (obj4 instanceof TL_stars.StarsTransaction) {
                    fbb.m1(cbbVar.getContext(), false, 0L, cbbVar.c, (TL_stars.StarsTransaction) ykcVar.H, cbbVar.b);
                    return;
                } else if ((obj4 instanceof TL_wallet.walletTransaction) && (T = LaunchActivity.T()) != null) {
                    T.presentFragment(new s4d());
                    return;
                } else {
                    return;
                }
            default:
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                ((orb) obj3).a0((ykc) obj);
                return;
        }
    }

    @Override
    public final void k(long j) {
        ((c6b) this.b).f();
    }

    @Override
    public final void o(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final void onFinishVideoRecording(String str, long j) {
        xmb xmbVar = (xmb) this.b;
        xnb xnbVar = xmbVar.a;
        tg9 tg9Var = xnbVar.P0;
        int i = xnbVar.c;
        if (tg9Var != null) {
            tg9Var.g(true);
        }
        if (xnbVar.q0()) {
            xnbVar.s.d();
        }
        if (xnbVar.H1 != null && xnbVar.C0 != null) {
            xnbVar.R1 = false;
            xnbVar.S1 = false;
            rd1 rd1Var = xnbVar.D0;
            if (rd1Var != null) {
                rd1Var.g(false);
            }
            if (j <= 800) {
                xnbVar.f(false, true);
                xnbVar.d0(false);
                xnbVar.K0.b(false, true);
                tg9 tg9Var2 = xnbVar.P0;
                if (tg9Var2 != null) {
                    tg9Var2.g(true);
                }
                try {
                    xnbVar.H1.delete();
                    xnbVar.H1 = null;
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                if (str != null) {
                    try {
                        new File(str).delete();
                        return;
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                        return;
                    }
                }
                return;
            }
            xnbVar.i0(false, true);
            hkb o = hkb.o(xnbVar.H1, str, j);
            o.J0 = xnbVar.w0;
            o.K0 = xnbVar.x0;
            o.A();
            xnbVar.f(false, true);
            xnbVar.d0(false);
            xnbVar.K0.b(false, true);
            tg9 tg9Var3 = xnbVar.P0;
            if (tg9Var3 != null) {
                tg9Var3.g(true);
            }
            if (xnbVar.B0.i()) {
                xnbVar.H1 = null;
                o.P = 1.0f;
                if (xnbVar.B0.l(o)) {
                    hkb a = hkb.a(xnbVar.B0.getLayout(), xnbVar.B0.getContent());
                    xnbVar.L1 = a;
                    dmb.a(i, a);
                    xnbVar.M1 = false;
                    int videoWidth = xnbVar.C0.getVideoWidth();
                    int videoHeight = xnbVar.C0.getVideoHeight();
                    if (videoWidth > 0 && videoHeight > 0) {
                        hkb hkbVar = xnbVar.L1;
                        hkbVar.k0 = videoWidth;
                        hkbVar.l0 = videoHeight;
                        hkbVar.z();
                    }
                }
                xnbVar.m0(true);
                return;
            }
            xnbVar.L1 = o;
            dmb.a(i, o);
            xnbVar.M1 = false;
            int videoWidth2 = xnbVar.C0.getVideoWidth();
            int videoHeight2 = xnbVar.C0.getVideoHeight();
            if (videoWidth2 > 0 && videoHeight2 > 0) {
                hkb hkbVar2 = xnbVar.L1;
                hkbVar2.k0 = videoWidth2;
                hkbVar2.l0 = videoHeight2;
                hkbVar2.z();
            }
            xnbVar.K(new vmb(xmbVar, (byte) 3), 0L);
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 17:
                r71 r71Var = (r71) obj2;
                pqb pqbVar = (pqb) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < pqbVar.a.size(); i++) {
                    oqb oqbVar = (oqb) pqbVar.a.get(i);
                    ?? obj3 = new Object();
                    obj3.a = oqbVar.a;
                    obj3.b = oqbVar.d;
                    obj3.c = oqbVar.e;
                    obj3.d = oqbVar.b;
                    obj3.e = oqbVar.c;
                    arrayList.add(obj3);
                }
                r71Var.a(arrayList);
                return;
            default:
                gfb gfbVar = (gfb) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    zf4.b("objimg: no objects");
                    return;
                }
                int i2 = ((ft5) list.get(0)).c;
                String[] strArr = k9f.a;
                String str = null;
                if (strArr == null) {
                    strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                    k9f.a = strArr;
                }
                if (i2 >= 0 && i2 < strArr.length) {
                    str = strArr[i2];
                }
                gfbVar.d0 = str;
                StringBuilder sb = new StringBuilder("objimg: detected #");
                sb.append(((ft5) list.get(0)).c);
                sb.append(" ");
                sb.append(gfbVar.d0);
                sb.append(" ");
                nu9.s(((ft5) list.get(0)).a, sb);
                sy3.g(gfbVar.d0);
                return;
        }
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                ((mwa) obj).getMessagesController().M3(1);
                return;
            case 20:
                pgb pgbVar = (pgb) obj;
                pgbVar.e.presentFragment(new StickersActivity(pgbVar.d ? 1 : 0, null));
                deVar.dismiss();
                return;
            default:
                bm.x1((qgb) obj);
                deVar.dismiss();
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int s;
        fc7 fc7Var;
        cd9 x;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                nua nuaVar = (nua) obj;
                ImageReceiver imageReceiver2 = nuaVar.d;
                ImageReceiver imageReceiver3 = nuaVar.c;
                if (z && !z2 && (fc7Var = nuaVar.n) != null && fc7Var.y2() && imageReceiver3.m() != null) {
                    if (imageReceiver2.m() != null) {
                        imageReceiver2.m().recycle();
                    }
                    imageReceiver2.d0(Utilities.D(imageReceiver3.m(), false));
                }
                if (z && !z2 && nuaVar.x0 && imageReceiver3.m() != null) {
                    int K0 = bm.K0(imageReceiver3.m());
                    nuaVar.a = K0;
                    CheckBoxBase checkBoxBase = nuaVar.S;
                    if (checkBoxBase != null && checkBoxBase.x != (s = p0c.s(K0, p0c.p1(0.25f, -1)))) {
                        checkBoxBase.x = s;
                        checkBoxBase.b();
                        return;
                    }
                    return;
                }
                return;
            default:
                rfb rfbVar = (rfb) obj;
                if (z && !z2 && (x = imageReceiver.x()) != null) {
                    rfbVar.q(x);
                    return;
                }
                return;
        }
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        View view = ((q6b) this.b).b;
        if (view instanceof im1) {
            ((im1) view).X();
        } else {
            view.invalidate();
        }
    }

    private final void n(ImageReceiver imageReceiver) {
    }

    private final void p(ImageReceiver imageReceiver) {
    }

    private final void l(int i, Drawable drawable) {
    }

    private final void m(int i, Drawable drawable) {
    }

    @Override
    public final void o0(float f, int i) {
    }
}
