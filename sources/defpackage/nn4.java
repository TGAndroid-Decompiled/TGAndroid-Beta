package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class nn4 extends e11 {
    public int R1;
    public final qp7 S1;
    public final ArrayList T1;
    public final FrameLayout U1;
    public mn4 V1;
    public final TextView W1;
    public final ArrayList X1;
    public final ArrayList Y1;

    public nn4(e eVar, qp7 qp7Var, ArrayList arrayList) {
        super(eVar, false);
        ArrayList arrayList2 = new ArrayList();
        this.T1 = arrayList2;
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.S1 = qp7Var;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        Y0(false);
        this.n1.setTitle(V0(null));
        E(ord.v0(null, ord.b5, false));
        this.R1 = this.I0;
        TextView textView = new TextView(getContext());
        this.W1 = textView;
        textView.setTextSize(1, 14.0f);
        qsd.X(textView, ord.Bi, null);
        textView.setTypeface(an.o());
        textView.setBackground(grd.f(ord.xi, 8.0f));
        textView.setText(qo6.M0(2131750564, null));
        textView.setGravity(17);
        textView.setOnClickListener(new pk3(this, (byte) 13));
        FrameLayout.LayoutParams d = tzg.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f);
        int i = d.leftMargin;
        int i2 = this.v0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(textView, d);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.U1 = frameLayout;
        this.b.addView(frameLayout, tzg.d(-1, 100.0f, 80, 6.0f, 0.0f, 6.0f, 0.0f));
        X0();
    }

    public static void W0(e eVar, qp7 qp7Var, bp4 bp4Var) {
        long currentTimeMillis = System.currentTimeMillis();
        ?? tLMethod = new TLMethod();
        ?? tLObject = new TLObject();
        tLMethod.chatlist = tLObject;
        tLObject.filter_id = qp7Var.a;
        eVar.getConnectionsManager().sendRequest(tLMethod, new wv0(eVar, qp7Var, bp4Var, currentTimeMillis, (byte) 1));
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        mn4 mn4Var = new mn4(this);
        this.V1 = mn4Var;
        return mn4Var;
    }

    @Override
    public final CharSequence F0() {
        return V0(null);
    }

    @Override
    public final void L0(b6b b6bVar) {
        oo9 oo9Var = this.m1;
        oo9Var.setOverScrollMode(2);
        oo9Var.setOnItemClickListener(new t(this, (byte) 29));
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93.h);
        lh3Var.n(350L);
        oo9Var.setItemAnimator(lh3Var);
    }

    public final void U0() {
        qp7 qp7Var;
        e eVar;
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            qp7Var = this.S1;
            int size = qp7Var.h.size();
            eVar = this.q1;
            if (i >= size) {
                break;
            }
            long longValue = ((Long) qp7Var.h.get(i)).longValue();
            if (longValue < 0 && zn4.r0(eVar.getMessagesController().O0(Long.valueOf(-longValue)))) {
                arrayList.add(eVar.getMessagesController().n1(longValue));
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            dismiss();
            eVar.presentFragment(new wm4(qp7Var, null));
            return;
        }
        f0d f0dVar = new f0d();
        ?? tLObject = new TLObject();
        f0dVar.chatlist = tLObject;
        tLObject.filter_id = qp7Var.a;
        f0dVar.peers = arrayList;
        f0dVar.title = "";
        eVar.getConnectionsManager().sendRequest(f0dVar, new sg(this, (byte) 26));
    }

    public final CharSequence V0(x8b x8bVar) {
        Object obj;
        Paint.FontMetricsInt fontMetricsInt;
        qp7 qp7Var = this.S1;
        if (qp7Var != null) {
            if (x8bVar == null) {
                fontMetricsInt = null;
            } else {
                fontMetricsInt = x8bVar.getPaint().getFontMetricsInt();
            }
            obj = vh7.O5(p24.m(new SpannableStringBuilder(qp7Var.b), fontMetricsInt, false, null, 0), qp7Var.c, fontMetricsInt, false);
        } else {
            obj = "";
        }
        return qo6.V(null, null, 2131750561, obj);
    }

    public final void X0() {
        int i;
        int i2;
        ArrayList arrayList = this.T1;
        if (arrayList.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        this.W1.setVisibility(i);
        int M = an.M(6.0f);
        int M2 = an.M(6.0f);
        if (arrayList.isEmpty()) {
            i2 = an.M(68.0f);
        } else {
            i2 = 0;
        }
        this.m1.setPadding(M, 0, M2, i2);
    }

    public final void Y0(boolean z) {
        ArrayList arrayList = this.X1;
        arrayList.clear();
        ArrayList arrayList2 = this.Y1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        ?? naVar = new na(0, false);
        naVar.d = null;
        arrayList2.add(naVar);
        ArrayList arrayList3 = this.T1;
        if (!arrayList3.isEmpty()) {
            arrayList2.add(rn4.d(null));
            arrayList2.add(new na(8, false));
            for (int i = 0; i < arrayList3.size(); i++) {
                ?? naVar2 = new na(7, false);
                naVar2.m = (TL_chatlists.TL_exportedChatlistInvite) arrayList3.get(i);
                arrayList2.add(naVar2);
            }
        }
        mn4 mn4Var = this.V1;
        if (mn4Var != null) {
            if (z) {
                mn4Var.E(arrayList, arrayList2);
            } else {
                this.m1.getAdapter().f();
            }
        }
    }

    @Override
    public final void m0() {
        int v0;
        super.m0();
        try {
            if (this.I0 == this.R1 && (v0 = ord.v0(null, ord.b5, false)) != this.I0) {
                E(v0);
                this.R1 = this.I0;
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
