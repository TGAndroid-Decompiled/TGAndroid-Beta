package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class vj4 extends d01 {
    public int R1;
    public final ni7 S1;
    public final ArrayList T1;
    public final FrameLayout U1;
    public uj4 V1;
    public final TextView W1;
    public final ArrayList X1;
    public final ArrayList Y1;

    public vj4(e eVar, ni7 ni7Var, ArrayList arrayList) {
        super(eVar, false);
        ArrayList arrayList2 = new ArrayList();
        this.T1 = arrayList2;
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.S1 = ni7Var;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        Y0(false);
        this.n1.setTitle(V0(null));
        E(aje.v0(null, aje.b5, false));
        this.R1 = this.I0;
        TextView textView = new TextView(getContext());
        this.W1 = textView;
        textView.setTextSize(1, 14.0f);
        cke.X(textView, aje.Bi, null);
        textView.setTypeface(nm.o());
        textView.setBackground(sie.f(aje.xi, 8.0f));
        textView.setText(ki6.M0(2131750564, null));
        textView.setGravity(17);
        textView.setOnClickListener(new th3(this, (byte) 13));
        FrameLayout.LayoutParams d = nqh.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f);
        int i = d.leftMargin;
        int i2 = this.v0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(textView, d);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.U1 = frameLayout;
        this.b.addView(frameLayout, nqh.d(-1, 100.0f, 80, 6.0f, 0.0f, 6.0f, 0.0f));
        X0();
    }

    public static void W0(e eVar, ni7 ni7Var, zk4 zk4Var) {
        long currentTimeMillis = System.currentTimeMillis();
        ?? tLMethod = new TLMethod();
        ?? tLObject = new TLObject();
        tLMethod.chatlist = tLObject;
        tLObject.filter_id = ni7Var.a;
        eVar.getConnectionsManager().sendRequest(tLMethod, new wu0(eVar, ni7Var, zk4Var, currentTimeMillis, (byte) 1));
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        uj4 uj4Var = new uj4(this);
        this.V1 = uj4Var;
        return uj4Var;
    }

    @Override
    public final CharSequence F0() {
        return V0(null);
    }

    @Override
    public final void L0(zua zuaVar) {
        kf9 kf9Var = this.m1;
        kf9Var.setOverScrollMode(2);
        kf9Var.setOnItemClickListener(new t(this, (byte) 29));
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(h63.h);
        qe3Var.n(350L);
        kf9Var.setItemAnimator(qe3Var);
    }

    public final void U0() {
        ni7 ni7Var;
        e eVar;
        ArrayList<p5c> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ni7Var = this.S1;
            int size = ni7Var.h.size();
            eVar = this.q1;
            if (i >= size) {
                break;
            }
            long longValue = ((Long) ni7Var.h.get(i)).longValue();
            if (longValue < 0 && hk4.r0(eVar.getMessagesController().O0(Long.valueOf(-longValue)))) {
                arrayList.add(eVar.getMessagesController().n1(longValue));
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            dismiss();
            eVar.presentFragment(new ej4(ni7Var, null));
            return;
        }
        isd isdVar = new isd();
        ?? tLObject = new TLObject();
        isdVar.chatlist = tLObject;
        tLObject.filter_id = ni7Var.a;
        isdVar.peers = arrayList;
        isdVar.title = "";
        eVar.getConnectionsManager().sendRequest(isdVar, new fg(this, (byte) 25));
    }

    public final CharSequence V0(vxa vxaVar) {
        Object obj;
        Paint.FontMetricsInt fontMetricsInt;
        ni7 ni7Var = this.S1;
        if (ni7Var != null) {
            if (vxaVar == null) {
                fontMetricsInt = null;
            } else {
                fontMetricsInt = vxaVar.getPaint().getFontMetricsInt();
            }
            obj = xa7.P5(nz3.m(new SpannableStringBuilder(ni7Var.b), fontMetricsInt, false, null, 0), ni7Var.c, fontMetricsInt, false);
        } else {
            obj = "";
        }
        return ki6.V(null, null, 2131750561, obj);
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
        int M = nm.M(6.0f);
        int M2 = nm.M(6.0f);
        if (arrayList.isEmpty()) {
            i2 = nm.M(68.0f);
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
        ?? laVar = new la(0, false);
        laVar.d = null;
        arrayList2.add(laVar);
        ArrayList arrayList3 = this.T1;
        if (!arrayList3.isEmpty()) {
            arrayList2.add(zj4.d(null));
            arrayList2.add(new la(8, false));
            for (int i = 0; i < arrayList3.size(); i++) {
                ?? laVar2 = new la(7, false);
                laVar2.m = (TL_chatlists.TL_exportedChatlistInvite) arrayList3.get(i);
                arrayList2.add(laVar2);
            }
        }
        uj4 uj4Var = this.V1;
        if (uj4Var != null) {
            if (z) {
                uj4Var.E(arrayList, arrayList2);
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
            if (this.I0 == this.R1 && (v0 = aje.v0(null, aje.b5, false)) != this.I0) {
                E(v0);
                this.R1 = this.I0;
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
