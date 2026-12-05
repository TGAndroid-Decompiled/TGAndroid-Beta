package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class ei4 extends mz0 {
    public int O1;
    public final qg7 P1;
    public final ArrayList Q1;
    public final FrameLayout R1;
    public di4 S1;
    public final TextView T1;
    public final ArrayList U1;
    public final ArrayList V1;

    public ei4(e eVar, qg7 qg7Var, ArrayList arrayList) {
        super(eVar, false);
        ArrayList arrayList2 = new ArrayList();
        this.Q1 = arrayList2;
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        this.P1 = qg7Var;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        X0(false);
        this.k1.setTitle(U0(null));
        G(lvb.w0(null, lvb.h5, false));
        this.O1 = this.F0;
        TextView textView = new TextView(getContext());
        this.T1 = textView;
        textView.setTextSize(1, 14.0f);
        jwb.X(textView, lvb.Ji, null);
        textView.setTypeface(pl.o());
        textView.setBackground(dvb.f(lvb.Fi, 8.0f));
        textView.setText(ag6.M0(2131750598, null));
        textView.setGravity(17);
        textView.setOnClickListener(new kj3(this, (byte) 11));
        FrameLayout.LayoutParams d = j0f.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f);
        int i = d.leftMargin;
        int i2 = this.s0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(textView, d);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.R1 = frameLayout;
        this.b.addView(frameLayout, j0f.d(-1, 100.0f, 80, 6.0f, 0.0f, 6.0f, 0.0f));
        W0();
    }

    public static void V0(e eVar, qg7 qg7Var, zx3 zx3Var) {
        long currentTimeMillis = System.currentTimeMillis();
        TL_chatlists.TL_chatlists_getExportedInvites tL_chatlists_getExportedInvites = new TL_chatlists.TL_chatlists_getExportedInvites();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = qg7Var.a;
        eVar.getConnectionsManager().sendRequest(tL_chatlists_getExportedInvites, new eu0(eVar, qg7Var, zx3Var, currentTimeMillis, (byte) 1));
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        di4 di4Var = new di4(this);
        this.S1 = di4Var;
        return di4Var;
    }

    @Override
    public final CharSequence E0() {
        return U0(null);
    }

    @Override
    public final void K0(bua buaVar) {
        td9 td9Var = this.j1;
        td9Var.setOverScrollMode(2);
        td9Var.setOnItemClickListener(new u(this, (byte) 28));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        td9Var.setItemAnimator(yd3Var);
    }

    public final void T0() {
        qg7 qg7Var;
        e eVar;
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            qg7Var = this.P1;
            int size = qg7Var.h.size();
            eVar = this.n1;
            if (i >= size) {
                break;
            }
            long longValue = ((Long) qg7Var.h.get(i)).longValue();
            if (longValue < 0 && ri4.j0(eVar.getMessagesController().M0(Long.valueOf(-longValue)))) {
                arrayList.add(eVar.getMessagesController().j1(longValue));
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            dismiss();
            eVar.presentFragment(new nh4(qg7Var, null));
            return;
        }
        TL_chatlists.TL_chatlists_exportChatlistInvite tL_chatlists_exportChatlistInvite = new TL_chatlists.TL_chatlists_exportChatlistInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = qg7Var.a;
        tL_chatlists_exportChatlistInvite.peers = arrayList;
        tL_chatlists_exportChatlistInvite.title = "";
        eVar.getConnectionsManager().sendRequest(tL_chatlists_exportChatlistInvite, new gf(this, (byte) 27));
    }

    public final CharSequence U0(ywa ywaVar) {
        Object obj;
        Paint.FontMetricsInt fontMetricsInt;
        qg7 qg7Var = this.P1;
        if (qg7Var != null) {
            if (ywaVar == null) {
                fontMetricsInt = null;
            } else {
                fontMetricsInt = ywaVar.getPaint().getFontMetricsInt();
            }
            obj = e97.C5(ux3.m(new SpannableStringBuilder(qg7Var.b), fontMetricsInt, false, null, 0), qg7Var.c, fontMetricsInt, false);
        } else {
            obj = "";
        }
        return ag6.V(null, null, 2131750595, obj);
    }

    public final void W0() {
        int i;
        int i2;
        ArrayList arrayList = this.Q1;
        if (arrayList.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        this.T1.setVisibility(i);
        int M = pl.M(6.0f);
        int M2 = pl.M(6.0f);
        if (arrayList.isEmpty()) {
            i2 = pl.M(68.0f);
        } else {
            i2 = 0;
        }
        this.j1.setPadding(M, 0, M2, i2);
    }

    public final void X0(boolean z) {
        ArrayList arrayList = this.U1;
        arrayList.clear();
        ArrayList arrayList2 = this.V1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        ?? kaVar = new ka(0, false);
        kaVar.d = null;
        arrayList2.add(kaVar);
        ArrayList arrayList3 = this.Q1;
        if (!arrayList3.isEmpty()) {
            arrayList2.add(ii4.d(null));
            arrayList2.add(new ka(8, false));
            for (int i = 0; i < arrayList3.size(); i++) {
                ?? kaVar2 = new ka(7, false);
                kaVar2.m = (TL_chatlists.TL_exportedChatlistInvite) arrayList3.get(i);
                arrayList2.add(kaVar2);
            }
        }
        di4 di4Var = this.S1;
        if (di4Var != null) {
            if (z) {
                di4Var.E(arrayList, arrayList2);
            } else {
                this.j1.getAdapter().f();
            }
        }
    }

    @Override
    public final void l0() {
        int w0;
        super.l0();
        try {
            if (this.F0 == this.O1 && (w0 = lvb.w0(null, lvb.h5, false)) != this.F0) {
                G(w0);
                this.O1 = this.F0;
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
