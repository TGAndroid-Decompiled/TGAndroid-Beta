package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import com.google.android.gms.tasks.OnSuccessListener;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.StickersActivity;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpTransceiver;
public final class uv9 implements NativeLifecycleLock.NativeDisposer, hb9, dl3, lx7, hf9, gb9, a9b, yg2, ui7, xq5, te, v4g, sjf, c05, iy2, ka4, wjf, r88, fh0, OnSuccessListener, yeb {
    public final byte a;
    public final Object b;

    public uv9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void I(ImageReceiver imageReceiver) {
        byte b = this.a;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        View view = ((bya) this.b).b;
        if (view instanceof wl1) {
            ((wl1) view).W();
        } else {
            view.invalidate();
        }
    }

    @Override
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        int s;
        z77 z77Var;
        a79 x;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                wla wlaVar = (wla) obj;
                ImageReceiver imageReceiver2 = wlaVar.d;
                ImageReceiver imageReceiver3 = wlaVar.c;
                if (z && !z2 && (z77Var = wlaVar.n) != null && z77Var.E2() && imageReceiver3.m() != null) {
                    if (imageReceiver2.m() != null) {
                        imageReceiver2.m().recycle();
                    }
                    imageReceiver2.d0(Utilities.E(imageReceiver3.m(), false));
                }
                if (z && !z2 && wlaVar.A0 && imageReceiver3.m() != null) {
                    int K0 = pm.K0(imageReceiver3.m());
                    wlaVar.a = K0;
                    CheckBoxBase checkBoxBase = wlaVar.V;
                    if (checkBoxBase != null && checkBoxBase.x != (s = ave.s(K0, ave.q1(0.25f, -1)))) {
                        checkBoxBase.x = s;
                        checkBoxBase.b();
                        return;
                    }
                    return;
                }
                return;
            default:
                p6b p6bVar = (p6b) obj;
                if (z && !z2 && (x = imageReceiver.x()) != null) {
                    p6bVar.q(x);
                    return;
                }
                return;
        }
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        ut5 J0 = pm.J0(qbgVar, false);
        ((o2a) this.b).setPadding(J0.a, J0.b, J0.c, J0.d);
        return qbg.b;
    }

    @Override
    public final void a(String str) {
        t8b storiesController;
        tla tlaVar = (tla) ((sca) this.b).e;
        storiesController = tlaVar.getStoriesController();
        storiesController.q(tlaVar.c1, str, new nja(tlaVar, (byte) 1));
    }

    @Override
    public final void b(Canvas canvas) {
        asa asaVar = (asa) this.b;
        canvas.save();
        canvas.translate(asaVar.a.getX(), asaVar.a.getY());
        asaVar.a.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void c(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                t7a t7aVar = (t7a) obj;
                if (t7aVar != null) {
                    t7aVar.c();
                    return;
                }
                return;
            default:
                l8b l8bVar = (l8b) obj;
                if (z) {
                    l8bVar.p(30, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 20:
                ly4 ly4Var = (ly4) obj;
                if (i == 1) {
                    ly4Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    ly4Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
            default:
                ye2 ye2Var = (ye2) obj;
                if (i == 1) {
                    ye2Var.a(Boolean.TRUE, null);
                    return;
                } else if (i != 3) {
                    ye2Var.a(Boolean.FALSE, null);
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void dispose(long j) {
        ((RtpTransceiver) this.b).lambda$dispose$10(j);
    }

    @Override
    public final void e(float r18, float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uv9.e(float, float, int, android.view.View):void");
    }

    @Override
    public final boolean f(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                b0a b0aVar = (b0a) obj;
                xc xcVar = b0aVar.c;
                z77 E = xcVar.E(i);
                b0a b0aVar2 = (b0a) xcVar.d;
                if (E == null) {
                    return false;
                }
                if (!b0aVar.M.R()) {
                    b0aVar.M.j();
                    xcVar.m(0, b0aVar2.r);
                }
                if (b0aVar.M.R()) {
                    b0aVar.M.m(E, view, 0);
                    if (!b0aVar.M.R()) {
                        xcVar.m(0, b0aVar2.r);
                    }
                    bj4 bj4Var = b0aVar.N;
                    int j1 = E.j1();
                    bj4Var.a = z77.E0(E.k);
                    bj4Var.b = j1;
                }
                return true;
            default:
                return ((g6a) obj).V0(i, view);
        }
    }

    @Override
    public final void g() {
        eia eiaVar = (eia) this.b;
        float progress = 1.0f - (eiaVar.d.getProgress() * 0.143f);
        wf0 wf0Var = eiaVar.a;
        wf0Var.setScaleX(progress);
        wf0Var.setScaleY(progress);
        eiaVar.invalidate();
    }

    @Override
    public final Object h(Integer num, Object obj) {
        return (CharSequence) ((vb) this.b).a((Integer) obj);
    }

    @Override
    public final void i(int i, int i2) {
        cqa cqaVar = (cqa) this.b;
        cqaVar.x = i;
        cqaVar.y = i2;
        zpa zpaVar = cqaVar.P;
        if (zpaVar != null) {
            zpaVar.invalidate();
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        e T;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 19:
                ((l0b) obj3).S((ArrayList) obj, (Integer) obj2, (Long) number, (ArrayList) serializable, (ArrayList) serializable2);
                return;
            default:
                k2b k2bVar = (k2b) obj3;
                aff affVar = (aff) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                Object obj4 = affVar.H;
                if (obj4 instanceof kyc) {
                    n2b.t1(k2bVar.getContext(), false, 0L, k2bVar.c, (kyc) affVar.H, k2bVar.b);
                    return;
                } else if ((obj4 instanceof TL_wallet.walletTransaction) && (T = LaunchActivity.T()) != null) {
                    T.presentFragment(new wzf());
                    return;
                } else {
                    return;
                }
        }
    }

    @Override
    public final void k(float f, Canvas canvas, RectF rectF, boolean z) {
        Path path = (Path) this.b;
        if (z) {
            return;
        }
        path.rewind();
        float pow = (float) Math.pow(f, 2.0d);
        path.addCircle((rectF.right + pm.M(7.0f)) - (pm.M(14.0f) * pow), (rectF.bottom + pm.M(7.0f)) - (pm.M(14.0f) * pow), pm.M(11.0f), Path.Direction.CW);
        canvas.clipPath(path, Region.Op.DIFFERENCE);
    }

    @Override
    public final void l(long j) {
        ((nxa) this.b).g();
    }

    @Override
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 24:
                p71 p71Var = (p71) obj2;
                ehb ehbVar = (ehb) obj;
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < ehbVar.a.size(); i++) {
                    dhb dhbVar = (dhb) ehbVar.a.get(i);
                    ?? obj3 = new Object();
                    obj3.a = dhbVar.a;
                    obj3.b = dhbVar.d;
                    obj3.c = dhbVar.e;
                    obj3.d = dhbVar.b;
                    obj3.e = dhbVar.c;
                    arrayList.add(obj3);
                }
                p71Var.a(arrayList);
                return;
            default:
                e6b e6bVar = (e6b) obj2;
                List list = (List) obj;
                if (list.size() <= 0) {
                    qe4.b("objimg: no objects");
                    return;
                }
                int i2 = ((tp5) list.get(0)).c;
                String[] strArr = r5i.a;
                String str = null;
                if (strArr == null) {
                    strArr = new String[]{"👥", "🔥", "📚", "🏔", "🧊", "🍱", null, "🚰", "🧸", "🗿", "🍔", "🚜", "🛷", "🐠", "🎪", null, "🪑", "🧔", "🌉", "🩰", "🐦", "🚣", "🏞", null, "🏭", "🎓", "🍶", "🌿", "🌸", "🛋", "😎", "🏗", "🎡", "🐠", "🤿", "🐶", "⛵", "🎨", "🏆", "🧗", "🏸", "🦁", "🚲", "🏟", null, "⛵", "🙂", "🏄", "🍟", "🌇", "🌭", "🩳", "🚌", "🐂", "🌌", "🐹", "🪨", "👥", "👗", "👣", null, "🐻", "🍽", "🗼", "🧱", "🗑", "👤", "🏄", "👙", "🎢", "🏕", "🎠", "🚽", "😆", "🎈", "🎤", "👗", "🚧", "📦", "🐠", "🧺", "🌼", "🛒", "🥊", "💍", "💎", "🎰", "🚗", "🪜", "💻", "🍳", "📽️", "🪑", "🖼", "🍷", "🚢", "🛳", "👥", "🧗", "🕳", "👔", "🛠", "🌊", "🤡", "🎉", "🚴", "☄️", "🎓", "🏟", "🎄", "⛪", "🕰", "👨", "🐄", "🌴", "🖥", "🥌", "🍲", "🐱", "🧃", "🍚", null, "👥", "🏙", null, "🧸", "🍪", "🟩", "🕎", "🧶", "🛹", "✂️", "💅", "🥤", "🍴", "📜", null, "👘", "🧸", "📱", "🚦", "❄️", "🇵🇷", "⛓", "💃", "🏜", "🎅", "🦃", "🤵", "👄", "🏜", "🦕", "👳\u200d♂️", "🔥", "🛏", "🥽", "🐉", "🛋", "🛷", "🧢", "📋", "🎩", "🍨", "🐎", "🧶", "👕", "🧣", "🏖", "⚽", "🖤", "🎧", "🏛", "🚘", "🛹", "🦢", "🍖", "🥅", "🧁", "🐕", "🚤", "🌳", "☕", "⚽", "🧸", "🍲", "🧍", "📖", "🍉", "🍜", "✨", "💼", "🌳", "🐕", "🌲", "🚩", "⛵", "🦶", "🧥", null, "🛏", null, "🛁", "🗻", "🤸\u200d♀️", "👂", "🌸", "🐚", "👵", "🏛", "👁️", "🛏", "⚖️", "🎒", "🐎", "✨", "🛸", "💇", "🧸", "👥", "🪟", "🌟", "🐱", "🐄", "🐞", "❄️", "💍", "🚪", "💎", "🧶", "🏺", "🧥", "❤️", "💪", "🏍", "💰", "🕌", "🍽", "💃", "🛶", "🏖", "🧾", "🏞", "🚨", "🐴", "🧥", "📯", "⌚", "🧱", "🤿", "👖", "🏊", "🎸", "🎭", "🤘", "🌕", "🧥", "💍", "📱", "🪖", "🍽", "🎉", "🌌", "📰", "🗞", null, "🎹", "🪴", "🛂", "🐧", "🐕", "🏰", "🏵", "🏇", "📝", "🎶", "⛵", "🍕", "🐾", "🧵", "🐦", "🛹", "🏄", "🏉", "💄", "🏞", "🏁", "🚣", "🛣", "🏃", "🛋", "🏠", "⭐", "🏅", "👟", "🚤", "🪐", "😴", "🤲", "🏊", "🏫", "🍣", "🛋", "🦸", "😎", "⛷", "🚢", "🎵", "📚", "🏙", "🌋", "📺", "🐎", "💉", "🚆", "🚪", "🥤", "🚗", "👜", "💡", "🎫", "🍷", "🍗", "🎡", "🏄", "💻", null, null, "🏡", "🎣", "❤️", "🌱", "☕", "🍞", "🏖", null, "🏛", "🚁", "⛰", "🦆", "🌱", "🐢", "🐊", "🎶", "👟", "🧶", "💍", "🎤", "🎡", "🏂", "🚤", "🧱", "🚀", "🏠", "🏖", "🌈", "🌿", "👨", "🌷", "👗", "🏞", "🐶", "🦸", "🌸", "🍽", "🔊", "⛪", "🏢", "✈️", "🐾", "🐂", "🪑", "🛕", "🦋", "👠", "🏃", "🪡", "🍳", "🏰", "🌌", "🐛", "🏎", null, "✈️", "🚣", "🧵", "🤵", "🎢", "🍲", "🥦", "🚲", "👖", "🪴", "🗄", "🎂", "💺", "✈️", null, "🌫", "🎆", "🚜", "🦭", "📚", "💇", "⚡", "🚐", "🐱", "🚗", "👖", "🌾", "🤿", "☔", "🛣", "⛵", "🐶", "🔳", "🍽", "👰", "💧", null, "🍴", "🚙", "👶", "👓", "🚗", "✈️", "✋", "🐎", "🏞", "🍽", "⚾", "🍷", "👰", "🌿", "🥧", "🎒", "🃏", "🦹", "🪖", "🛶", "🤳", "🛺", "🏚", "🏹", "🚀", null, "⛈", "⛑"};
                    r5i.a = strArr;
                }
                if (i2 >= 0 && i2 < strArr.length) {
                    str = strArr[i2];
                }
                e6bVar.g0 = str;
                StringBuilder sb = new StringBuilder("objimg: detected #");
                sb.append(((tp5) list.get(0)).c);
                sb.append(" ");
                sb.append(e6bVar.g0);
                sb.append(" ");
                dd8.q(((tp5) list.get(0)).a, sb);
                wx3.g(e6bVar.g0);
                return;
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                ((aoa) obj).getMessagesController().O3(1);
                return;
            case 27:
                m7b m7bVar = (m7b) obj;
                m7bVar.e.presentFragment(new StickersActivity(m7bVar.d ? 1 : 0, null));
                bfVar.dismiss();
                return;
            default:
                pm.x1((yc) obj);
                bfVar.dismiss();
                return;
        }
    }

    @Override
    public final void s(long j, h48 h48Var) {
        p7h.a(j, h48Var, ((q3a) this.b).c);
    }

    @Override
    public final boolean t(jl3 jl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, l6f l6fVar) {
        sk3 sk3Var = (sk3) this.b;
        int i3 = sk3Var.N0;
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = sk3Var.F0;
        for (bj4 bj4Var : hashMap.keySet()) {
            arrayList2.add((z77) hashMap.get(bj4Var));
        }
        hashMap.clear();
        sk3Var.Q(false);
        boolean z3 = true;
        if (arrayList.size() <= 1 && ((vi7) arrayList.get(0)).a != zhf.h(l5.a(i3).a).e() && charSequence == null) {
            long j = ((vi7) arrayList.get(0)).a;
            Bundle m = os2.m("scrollToTopOnResume", true);
            if (nth.B(j)) {
                m.putInt("enc_id", (int) (j & 4294967295L));
            } else {
                if (nth.D(j)) {
                    m.putLong("user_id", j);
                } else {
                    m.putLong("chat_id", -j);
                }
                if (!gg7.w1(l5.a(i3).a).C(m, jl3Var, null, null)) {
                    return true;
                }
            }
            wu1 wu1Var = new wu1(m);
            jl3Var.presentFragment(wu1Var, true);
            wu1Var.tc(arrayList2);
            return true;
        }
        int i4 = 0;
        while (i4 < arrayList.size()) {
            long j2 = ((vi7) arrayList.get(i4)).a;
            if (charSequence != null) {
                hba.B(l5.a(i3).a).q0(fba.d(charSequence.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            hba.B(l5.a(i3).a).p0(arrayList2, j2, false, false, true, 0, 0, null, -1, 0L, 0L, null);
            i4++;
            z3 = z3;
        }
        boolean z4 = z3;
        jl3Var.finishFragment();
        return z4;
    }

    @Override
    public final void t0(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final boolean w(jl3 jl3Var) {
        return false;
    }

    private final void p(ImageReceiver imageReceiver) {
    }

    private final void r(ImageReceiver imageReceiver) {
    }

    private final void m(int i, Drawable drawable) {
    }

    private final void n(int i, Drawable drawable) {
    }

    @Override
    public final void G0(float f, int i) {
    }

    @Override
    public final void o(View view, float f, float f2) {
    }
}
