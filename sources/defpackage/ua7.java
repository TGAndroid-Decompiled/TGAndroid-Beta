package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ua7 extends FrameLayout implements kvb {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final md0 d;
    public final tta e;
    public final int f;
    public final boolean h;
    public final wn4 n;
    public boolean r;
    public iwb s;
    public int w;

    public ua7(Context context, int i, k97 k97Var, TLRPC.Chat chat) {
        super(context);
        boolean z;
        int i2;
        long j;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.f = i;
        if (!k97Var.h4() && !k97.R4(k97Var.k)) {
            z = false;
        } else {
            z = true;
        }
        this.h = z;
        wn4 wn4Var = new wn4(context, null);
        this.n = wn4Var;
        wn4Var.e(svb.G8, svb.i6, -1);
        wn4Var.setViewType(13);
        wn4Var.setIsSingleCell(false);
        addView(wn4Var, n0f.c(-1.0f, -2));
        tta ttaVar = new tta(context);
        this.e = ttaVar;
        ttaVar.setTextSize(16);
        ttaVar.setEllipsizeByGradient(true);
        ttaVar.setRightPadding(ul.M(62.0f));
        addView(ttaVar, n0f.d(0, -2.0f, 19, 40.0f, 0.0f, 0.0f, 0.0f));
        md0 md0Var = new md0(context, false);
        this.d = md0Var;
        md0Var.setStyle(11);
        md0Var.setAvatarsTextSize(ul.M(22.0f));
        addView(md0Var, n0f.d(56, -1.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
        qwb.W(ttaVar, svb.E8, null);
        TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
        tL_messages_getMessageReadParticipants.msg_id = k97Var.f1();
        tL_messages_getMessageReadParticipants.peer = qh7.s1(i).j1(k97.B0(k97Var.k));
        ImageView imageView = new ImageView(context);
        addView(imageView, n0f.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            i2 = 2131232306;
        } else {
            i2 = 2131232364;
        }
        Drawable mutate = context.getDrawable(i2).mutate();
        qwb.x(this, mutate, svb.F8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        md0Var.setAlpha(0.0f);
        ttaVar.setAlpha(0.0f);
        TLRPC.Peer peer = k97Var.k.from_id;
        if (peer != null) {
            j = peer.user_id;
        } else {
            j = 0;
        }
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new ug(this, j, i, chat));
        int x0 = svb.x0(null, svb.I5, false);
        this.w = x0;
        setBackground(svb.Y(x0, 6, 0));
        setEnabled(false);
    }

    public final ce9 a() {
        iwb iwbVar = this.s;
        if (iwbVar != null) {
            return iwbVar;
        }
        iwb iwbVar2 = new iwb(getContext(), null, (byte) 9);
        this.s = iwbVar2;
        getContext();
        iwbVar2.setLayoutManager(new l96());
        this.s.i(new cs(this, (byte) 6));
        this.s.setAdapter(new ry0(this, (byte) 4));
        return this.s;
    }

    public final void b() {
        boolean z;
        md0 md0Var;
        String str;
        ArrayList arrayList = this.c;
        if (arrayList.size() > 0) {
            z = true;
        } else {
            z = false;
        }
        setEnabled(z);
        int i = 0;
        while (true) {
            md0Var = this.d;
            if (i >= 3) {
                break;
            }
            int size = arrayList.size();
            int i2 = this.f;
            if (i < size) {
                md0Var.b(i, i2, (TLObject) arrayList.get(i));
            } else {
                md0Var.b(i, i2, null);
            }
            i++;
        }
        if (arrayList.size() == 1) {
            md0Var.setTranslationX(ul.M(24.0f));
        } else if (arrayList.size() == 2) {
            md0Var.setTranslationX(ul.M(12.0f));
        } else {
            md0Var.setTranslationX(0.0f);
        }
        int M = ul.M((Math.min(2, arrayList.size() - 1) * 12) + 38);
        tta ttaVar = this.e;
        ttaVar.setRightPadding(M);
        md0Var.a(false);
        ArrayList arrayList2 = this.a;
        if (arrayList2.size() == 1 && arrayList.get(0) != null) {
            ttaVar.l(nx2.o((TLObject) arrayList.get(0)), false);
        } else if (arrayList2.size() == 0) {
            ttaVar.l(fg6.M0(2131747803, null), false);
        } else {
            if (this.h) {
                str = "MessagePlayed";
            } else {
                str = "MessageSeen";
            }
            ttaVar.l(fg6.G(arrayList2.size(), str, new Object[0]), false);
        }
        ttaVar.animate().alpha(1.0f).setDuration(220L).start();
        md0Var.animate().alpha(1.0f).setDuration(220L).start();
        wn4 wn4Var = this.n;
        wn4Var.animate().alpha(0.0f).setDuration(220L).setListener(new oi4(wn4Var)).start();
        iwb iwbVar = this.s;
        if (iwbVar != null) {
            iwbVar.getAdapter();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        boolean z = true;
        this.r = true;
        wn4 wn4Var = this.n;
        if (wn4Var.getVisibility() != 0) {
            z = false;
        }
        tta ttaVar = this.e;
        ttaVar.setVisibility(8);
        if (z) {
            wn4Var.setVisibility(8);
        }
        super.onMeasure(i, i2);
        if (z) {
            wn4Var.getLayoutParams().width = getMeasuredWidth();
            wn4Var.setVisibility(0);
        }
        ttaVar.setVisibility(0);
        ttaVar.getLayoutParams().width = getMeasuredWidth() - ul.M(40.0f);
        this.r = false;
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.r) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void updateColors() {
        try {
            int x0 = svb.x0(null, svb.I5, false);
            if (getBackground() != null && x0 != this.w) {
                this.w = x0;
                svb.H1(getBackground(), x0, true);
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
