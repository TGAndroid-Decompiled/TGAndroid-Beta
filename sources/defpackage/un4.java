package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tlgen.TLMethod_chatlists_exportChatlistInvite;
import org.telegram.tlgen.TLMethod_chatlists_getExportedInvites;
import org.telegram.ui.ActionBar.e;
public final class un4 extends k11 {
    public int R1;
    public final vp7 S1;
    public final ArrayList T1;
    public final FrameLayout U1;
    public tn4 V1;
    public final TextView W1;
    public final ArrayList X1;
    public final ArrayList Y1;

    public un4(e eVar, vp7 vp7Var, ArrayList arrayList) {
        super(eVar, false);
        ArrayList arrayList2 = new ArrayList();
        this.T1 = arrayList2;
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.S1 = vp7Var;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        Y0(false);
        this.n1.setTitle(V0(null));
        F(l8c.v0(null, l8c.b5, false));
        this.R1 = this.I0;
        TextView textView = new TextView(getContext());
        this.W1 = textView;
        textView.setTextSize(1, 14.0f);
        n9c.X(textView, l8c.Bi, null);
        textView.setTypeface(cn.o());
        textView.setBackground(d8c.f(l8c.xi, 8.0f));
        textView.setText(xo6.M0(2131750564, null));
        textView.setGravity(17);
        textView.setOnClickListener(new xk3(this, (byte) 13));
        FrameLayout.LayoutParams d = mgf.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f);
        int i = d.leftMargin;
        int i2 = this.v0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(textView, d);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.U1 = frameLayout;
        this.b.addView(frameLayout, mgf.d(-1, 100.0f, 80, 6.0f, 0.0f, 6.0f, 0.0f));
        X0();
    }

    public static void W0(e eVar, vp7 vp7Var, dp4 dp4Var) {
        long currentTimeMillis = System.currentTimeMillis();
        TLMethod_chatlists_getExportedInvites tLMethod_chatlists_getExportedInvites = new TLMethod_chatlists_getExportedInvites();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tLMethod_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = vp7Var.a;
        eVar.getConnectionsManager().sendRequest(tLMethod_chatlists_getExportedInvites, new bw0(eVar, vp7Var, dp4Var, currentTimeMillis, (byte) 1));
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        tn4 tn4Var = new tn4(this);
        this.V1 = tn4Var;
        return tn4Var;
    }

    @Override
    public final CharSequence F0() {
        return V0(null);
    }

    @Override
    public final void L0(i6b i6bVar) {
        uo9 uo9Var = this.m1;
        uo9Var.setOverScrollMode(2);
        uo9Var.setOnItemClickListener(new t(this, (byte) 29));
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        th3Var.o(m93.h);
        th3Var.n(350L);
        uo9Var.setItemAnimator(th3Var);
    }

    public final void U0() {
        vp7 vp7Var;
        e eVar;
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            vp7Var = this.S1;
            int size = vp7Var.h.size();
            eVar = this.q1;
            if (i >= size) {
                break;
            }
            long longValue = ((Long) vp7Var.h.get(i)).longValue();
            if (longValue < 0 && go4.q0(eVar.getMessagesController().N0(Long.valueOf(-longValue)))) {
                arrayList.add(eVar.getMessagesController().m1(longValue));
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            dismiss();
            eVar.presentFragment(new dn4(vp7Var, null));
            return;
        }
        TLMethod_chatlists_exportChatlistInvite tLMethod_chatlists_exportChatlistInvite = new TLMethod_chatlists_exportChatlistInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tLMethod_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = vp7Var.a;
        tLMethod_chatlists_exportChatlistInvite.peers = arrayList;
        tLMethod_chatlists_exportChatlistInvite.title = "";
        eVar.getConnectionsManager().sendRequest(tLMethod_chatlists_exportChatlistInvite, new ug(this, (byte) 26));
    }

    public final CharSequence V0(e9b e9bVar) {
        Object obj;
        Paint.FontMetricsInt fontMetricsInt;
        vp7 vp7Var = this.S1;
        if (vp7Var != null) {
            if (e9bVar == null) {
                fontMetricsInt = null;
            } else {
                fontMetricsInt = e9bVar.getPaint().getFontMetricsInt();
            }
            obj = fi7.O5(u24.m(new SpannableStringBuilder(vp7Var.b), fontMetricsInt, false, null, 0), vp7Var.c, fontMetricsInt, false);
        } else {
            obj = "";
        }
        return xo6.V(null, null, 2131750561, obj);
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
        int M = cn.M(6.0f);
        int M2 = cn.M(6.0f);
        if (arrayList.isEmpty()) {
            i2 = cn.M(68.0f);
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
            arrayList2.add(yn4.d(null));
            arrayList2.add(new na(8, false));
            for (int i = 0; i < arrayList3.size(); i++) {
                ?? naVar2 = new na(7, false);
                naVar2.m = (TL_chatlists.TL_exportedChatlistInvite) arrayList3.get(i);
                arrayList2.add(naVar2);
            }
        }
        tn4 tn4Var = this.V1;
        if (tn4Var != null) {
            if (z) {
                tn4Var.E(arrayList, arrayList2);
            } else {
                this.m1.getAdapter().f();
            }
        }
    }

    @Override
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.I0 == this.R1 && (v0 = l8c.v0(null, l8c.b5, false)) != this.I0) {
                F(v0);
                this.R1 = this.I0;
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
