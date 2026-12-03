package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class sh4 extends lz0 {
    public int O1;
    public final eg7 P1;
    public final ArrayList Q1;
    public final FrameLayout R1;
    public rh4 S1;
    public final TextView T1;
    public final ArrayList U1;
    public final ArrayList V1;

    public sh4(e eVar, eg7 eg7Var, ArrayList arrayList) {
        super(eVar, false);
        ArrayList arrayList2 = new ArrayList();
        this.Q1 = arrayList2;
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        this.P1 = eg7Var;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        X0(false);
        this.k1.setTitle(U0(null));
        H(wtb.w0(null, wtb.h5, false));
        this.O1 = this.F0;
        TextView textView = new TextView(getContext());
        this.T1 = textView;
        textView.setTextSize(1, 14.0f);
        uub.X(textView, wtb.Ji, null);
        textView.setTypeface(ol.o());
        textView.setBackground(ntb.f(wtb.Fi, 8.0f));
        textView.setText(of6.M0(2131750598, null));
        textView.setGravity(17);
        textView.setOnClickListener(new kj3(this, (byte) 11));
        FrameLayout.LayoutParams d = sye.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f);
        int i = d.leftMargin;
        int i2 = this.s0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(textView, d);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.R1 = frameLayout;
        this.b.addView(frameLayout, sye.d(-1, 100.0f, 80, 6.0f, 0.0f, 6.0f, 0.0f));
        W0();
    }

    public static void V0(e eVar, eg7 eg7Var, xx3 xx3Var) {
        long currentTimeMillis = System.currentTimeMillis();
        TL_chatlists.TL_chatlists_getExportedInvites tL_chatlists_getExportedInvites = new TL_chatlists.TL_chatlists_getExportedInvites();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = eg7Var.a;
        eVar.getConnectionsManager().sendRequest(tL_chatlists_getExportedInvites, new du0(eVar, eg7Var, xx3Var, currentTimeMillis, (byte) 1));
    }

    @Override
    public final kc9 B0(lc9 lc9Var) {
        rh4 rh4Var = new rh4(this);
        this.S1 = rh4Var;
        return rh4Var;
    }

    @Override
    public final CharSequence E0() {
        return U0(null);
    }

    @Override
    public final void K0(osa osaVar) {
        lc9 lc9Var = this.j1;
        lc9Var.setOverScrollMode(2);
        lc9Var.setOnItemClickListener(new u(this, (byte) 28));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        lc9Var.setItemAnimator(yd3Var);
    }

    public final void T0() {
        eg7 eg7Var;
        e eVar;
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            eg7Var = this.P1;
            int size = eg7Var.h.size();
            eVar = this.n1;
            if (i >= size) {
                break;
            }
            long longValue = ((Long) eg7Var.h.get(i)).longValue();
            if (longValue < 0 && gi4.j0(eVar.getMessagesController().M0(Long.valueOf(-longValue)))) {
                arrayList.add(eVar.getMessagesController().j1(longValue));
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            dismiss();
            eVar.presentFragment(new ch4(eg7Var, null));
            return;
        }
        TL_chatlists.TL_chatlists_exportChatlistInvite tL_chatlists_exportChatlistInvite = new TL_chatlists.TL_chatlists_exportChatlistInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = eg7Var.a;
        tL_chatlists_exportChatlistInvite.peers = arrayList;
        tL_chatlists_exportChatlistInvite.title = "";
        eVar.getConnectionsManager().sendRequest(tL_chatlists_exportChatlistInvite, new ff(this, (byte) 27));
    }

    public final CharSequence U0(kva kvaVar) {
        Object obj;
        Paint.FontMetricsInt fontMetricsInt;
        eg7 eg7Var = this.P1;
        if (eg7Var != null) {
            if (kvaVar == null) {
                fontMetricsInt = null;
            } else {
                fontMetricsInt = kvaVar.getPaint().getFontMetricsInt();
            }
            obj = s87.B5(sx3.m(new SpannableStringBuilder(eg7Var.b), fontMetricsInt, false, null, 0), eg7Var.c, fontMetricsInt, false);
        } else {
            obj = "";
        }
        return of6.V(null, null, 2131750595, obj);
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
        int M = ol.M(6.0f);
        int M2 = ol.M(6.0f);
        if (arrayList.isEmpty()) {
            i2 = ol.M(68.0f);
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
            arrayList2.add(wh4.d(null));
            arrayList2.add(new ka(8, false));
            for (int i = 0; i < arrayList3.size(); i++) {
                ?? kaVar2 = new ka(7, false);
                kaVar2.m = (TL_chatlists.TL_exportedChatlistInvite) arrayList3.get(i);
                arrayList2.add(kaVar2);
            }
        }
        rh4 rh4Var = this.S1;
        if (rh4Var != null) {
            if (z) {
                rh4Var.E(arrayList, arrayList2);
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
            if (this.F0 == this.O1 && (w0 = wtb.w0(null, wtb.h5, false)) != this.F0) {
                H(w0);
                this.O1 = this.F0;
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
