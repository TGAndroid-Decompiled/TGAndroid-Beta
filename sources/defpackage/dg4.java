package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class dg4 extends oy0 {
    public int S1;
    public final ke7 T1;
    public final ArrayList U1;
    public final FrameLayout V1;
    public cg4 W1;
    public final TextView X1;
    public final ArrayList Y1;
    public final ArrayList Z1;

    public dg4(e eVar, ke7 ke7Var, ArrayList arrayList) {
        super(eVar, false);
        ArrayList arrayList2 = new ArrayList();
        this.U1 = arrayList2;
        this.Y1 = new ArrayList();
        this.Z1 = new ArrayList();
        this.T1 = ke7Var;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        d1(false);
        this.o1.setTitle(a1(null));
        K(xrb.w0(null, xrb.h5, false));
        this.S1 = this.H0;
        TextView textView = new TextView(getContext());
        this.X1 = textView;
        textView.setTextSize(1, 14.0f);
        vsb.X(textView, xrb.Ji, null);
        textView.setTypeface(hl.o());
        textView.setBackground(prb.f(xrb.Fi, 8.0f));
        textView.setText(xd6.M0(2131750598, null));
        textView.setGravity(17);
        textView.setOnClickListener(new yh3(this, (byte) 11));
        FrameLayout.LayoutParams d = rwe.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f);
        int i = d.leftMargin;
        int i2 = this.u0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(textView, d);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.V1 = frameLayout;
        this.b.addView(frameLayout, rwe.d(-1, 100.0f, 80, 6.0f, 0.0f, 6.0f, 0.0f));
        c1();
    }

    public static void b1(e eVar, ke7 ke7Var, xw3 xw3Var) {
        long currentTimeMillis = System.currentTimeMillis();
        TL_chatlists.TL_chatlists_getExportedInvites tL_chatlists_getExportedInvites = new TL_chatlists.TL_chatlists_getExportedInvites();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = ke7Var.a;
        eVar.getConnectionsManager().sendRequest(tL_chatlists_getExportedInvites, new ft0(eVar, ke7Var, xw3Var, currentTimeMillis, (byte) 1));
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        cg4 cg4Var = new cg4(this);
        this.W1 = cg4Var;
        return cg4Var;
    }

    @Override
    public final CharSequence K0() {
        return a1(null);
    }

    @Override
    public final void Q0(rqa rqaVar) {
        ra9 ra9Var = this.n1;
        ra9Var.setOverScrollMode(2);
        ra9Var.setOnItemClickListener(new u(this, (byte) 28));
        lc3 lc3Var = new lc3();
        lc3Var.m = false;
        lc3Var.C = false;
        lc3Var.o(v43.h);
        lc3Var.n(350L);
        ra9Var.setItemAnimator(lc3Var);
    }

    public final void Z0() {
        ke7 ke7Var;
        e eVar;
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ke7Var = this.T1;
            int size = ke7Var.h.size();
            eVar = this.r1;
            if (i >= size) {
                break;
            }
            long longValue = ((Long) ke7Var.h.get(i)).longValue();
            if (longValue < 0 && qg4.i0(eVar.getMessagesController().M0(Long.valueOf(-longValue)))) {
                arrayList.add(eVar.getMessagesController().j1(longValue));
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            dismiss();
            eVar.presentFragment(new mf4(ke7Var, null));
            return;
        }
        TL_chatlists.TL_chatlists_exportChatlistInvite tL_chatlists_exportChatlistInvite = new TL_chatlists.TL_chatlists_exportChatlistInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = ke7Var.a;
        tL_chatlists_exportChatlistInvite.peers = arrayList;
        tL_chatlists_exportChatlistInvite.title = "";
        eVar.getConnectionsManager().sendRequest(tL_chatlists_exportChatlistInvite, new ye(this, (byte) 27));
    }

    public final CharSequence a1(nta ntaVar) {
        Object obj;
        Paint.FontMetricsInt fontMetricsInt;
        ke7 ke7Var = this.T1;
        if (ke7Var != null) {
            if (ntaVar == null) {
                fontMetricsInt = null;
            } else {
                fontMetricsInt = ntaVar.getPaint().getFontMetricsInt();
            }
            obj = a77.A5(bw3.m(new SpannableStringBuilder(ke7Var.b), fontMetricsInt, false, null, 0), ke7Var.c, fontMetricsInt, false);
        } else {
            obj = "";
        }
        return xd6.V(null, null, 2131750595, obj);
    }

    public final void c1() {
        int i;
        int i2;
        ArrayList arrayList = this.U1;
        if (arrayList.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        this.X1.setVisibility(i);
        int M = hl.M(6.0f);
        int M2 = hl.M(6.0f);
        if (arrayList.isEmpty()) {
            i2 = hl.M(68.0f);
        } else {
            i2 = 0;
        }
        this.n1.setPadding(M, 0, M2, i2);
    }

    public final void d1(boolean z) {
        ArrayList arrayList = this.Y1;
        arrayList.clear();
        ArrayList arrayList2 = this.Z1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        ?? kaVar = new ka(0, false);
        kaVar.d = null;
        arrayList2.add(kaVar);
        ArrayList arrayList3 = this.U1;
        if (!arrayList3.isEmpty()) {
            arrayList2.add(hg4.d(null));
            arrayList2.add(new ka(8, false));
            for (int i = 0; i < arrayList3.size(); i++) {
                ?? kaVar2 = new ka(7, false);
                kaVar2.m = (TL_chatlists.TL_exportedChatlistInvite) arrayList3.get(i);
                arrayList2.add(kaVar2);
            }
        }
        cg4 cg4Var = this.W1;
        if (cg4Var != null) {
            if (z) {
                cg4Var.E(arrayList, arrayList2);
            } else {
                this.n1.getAdapter().f();
            }
        }
    }

    @Override
    public final void q0() {
        int w0;
        super.q0();
        try {
            if (this.H0 == this.S1 && (w0 = xrb.w0(null, xrb.h5, false)) != this.H0) {
                K(w0);
                this.S1 = this.H0;
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
