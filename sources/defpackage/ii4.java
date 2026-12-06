package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class ii4 extends rz0 {
    public int O1;
    public final wg7 P1;
    public final ArrayList Q1;
    public final FrameLayout R1;
    public hi4 S1;
    public final TextView T1;
    public final ArrayList U1;
    public final ArrayList V1;

    public ii4(e eVar, wg7 wg7Var, ArrayList arrayList) {
        super(eVar, false);
        ArrayList arrayList2 = new ArrayList();
        this.Q1 = arrayList2;
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        this.P1 = wg7Var;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        X0(false);
        this.k1.setTitle(U0(null));
        G(svb.x0(null, svb.h5, false));
        this.O1 = this.F0;
        TextView textView = new TextView(getContext());
        this.T1 = textView;
        textView.setTextSize(1, 14.0f);
        qwb.X(textView, svb.Hi, null);
        textView.setTypeface(ul.o());
        textView.setBackground(jvb.f(svb.Di, 8.0f));
        textView.setText(fg6.M0(2131750599, null));
        textView.setGravity(17);
        textView.setOnClickListener(new qj3(this, (byte) 11));
        FrameLayout.LayoutParams d = n0f.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f);
        int i = d.leftMargin;
        int i2 = this.s0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(textView, d);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.R1 = frameLayout;
        this.b.addView(frameLayout, n0f.d(-1, 100.0f, 80, 6.0f, 0.0f, 6.0f, 0.0f));
        W0();
    }

    public static void V0(e eVar, wg7 wg7Var, dy3 dy3Var) {
        long currentTimeMillis = System.currentTimeMillis();
        TL_chatlists.TL_chatlists_getExportedInvites tL_chatlists_getExportedInvites = new TL_chatlists.TL_chatlists_getExportedInvites();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = wg7Var.a;
        eVar.getConnectionsManager().sendRequest(tL_chatlists_getExportedInvites, new ju0(eVar, wg7Var, dy3Var, currentTimeMillis, (byte) 1));
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hi4 hi4Var = new hi4(this);
        this.S1 = hi4Var;
        return hi4Var;
    }

    @Override
    public final CharSequence E0() {
        return U0(null);
    }

    @Override
    public final void K0(kua kuaVar) {
        ce9 ce9Var = this.j1;
        ce9Var.setOverScrollMode(2);
        ce9Var.setOnItemClickListener(new u(this, (byte) 28));
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63.h);
        ee3Var.n(350L);
        ce9Var.setItemAnimator(ee3Var);
    }

    public final void T0() {
        wg7 wg7Var;
        e eVar;
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            wg7Var = this.P1;
            int size = wg7Var.h.size();
            eVar = this.n1;
            if (i >= size) {
                break;
            }
            long longValue = ((Long) wg7Var.h.get(i)).longValue();
            if (longValue < 0 && vi4.j0(eVar.getMessagesController().M0(Long.valueOf(-longValue)))) {
                arrayList.add(eVar.getMessagesController().j1(longValue));
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            dismiss();
            eVar.presentFragment(new rh4(wg7Var, null));
            return;
        }
        TL_chatlists.TL_chatlists_exportChatlistInvite tL_chatlists_exportChatlistInvite = new TL_chatlists.TL_chatlists_exportChatlistInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = wg7Var.a;
        tL_chatlists_exportChatlistInvite.peers = arrayList;
        tL_chatlists_exportChatlistInvite.title = "";
        eVar.getConnectionsManager().sendRequest(tL_chatlists_exportChatlistInvite, new nf(this, (byte) 27));
    }

    public final CharSequence U0(hxa hxaVar) {
        Object obj;
        Paint.FontMetricsInt fontMetricsInt;
        wg7 wg7Var = this.P1;
        if (wg7Var != null) {
            if (hxaVar == null) {
                fontMetricsInt = null;
            } else {
                fontMetricsInt = hxaVar.getPaint().getFontMetricsInt();
            }
            obj = k97.C5(yx3.m(new SpannableStringBuilder(wg7Var.b), fontMetricsInt, false, null, 0), wg7Var.c, fontMetricsInt, false);
        } else {
            obj = "";
        }
        return fg6.V(null, null, 2131750596, obj);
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
        int M = ul.M(6.0f);
        int M2 = ul.M(6.0f);
        if (arrayList.isEmpty()) {
            i2 = ul.M(68.0f);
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
        ?? maVar = new ma(0, false);
        maVar.d = null;
        arrayList2.add(maVar);
        ArrayList arrayList3 = this.Q1;
        if (!arrayList3.isEmpty()) {
            arrayList2.add(mi4.d(null));
            arrayList2.add(new ma(8, false));
            for (int i = 0; i < arrayList3.size(); i++) {
                ?? maVar2 = new ma(7, false);
                maVar2.m = (TL_chatlists.TL_exportedChatlistInvite) arrayList3.get(i);
                arrayList2.add(maVar2);
            }
        }
        hi4 hi4Var = this.S1;
        if (hi4Var != null) {
            if (z) {
                hi4Var.E(arrayList, arrayList2);
            } else {
                this.j1.getAdapter().f();
            }
        }
    }

    @Override
    public final void l0() {
        int x0;
        super.l0();
        try {
            if (this.F0 == this.O1 && (x0 = svb.x0(null, svb.h5, false)) != this.F0) {
                G(x0);
                this.O1 = this.F0;
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
