package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class pm4 extends k01 {
    public int R1;
    public final ko7 S1;
    public final ArrayList T1;
    public final FrameLayout U1;
    public om4 V1;
    public final TextView W1;
    public final ArrayList X1;
    public final ArrayList Y1;

    public pm4(e eVar, ko7 ko7Var, ArrayList arrayList) {
        super(eVar, false);
        ArrayList arrayList2 = new ArrayList();
        this.T1 = arrayList2;
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.S1 = ko7Var;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        X0(false);
        this.n1.setTitle(U0(null));
        E(j6c.v0(null, j6c.b5, false));
        this.R1 = this.I0;
        TextView textView = new TextView(getContext());
        this.W1 = textView;
        textView.setTextSize(1, 14.0f);
        m7c.X(textView, j6c.Bi, null);
        textView.setTypeface(cm.o());
        textView.setBackground(b6c.f(j6c.xi, 8.0f));
        textView.setText(on6.M0(2131750600, null));
        textView.setGravity(17);
        textView.setOnClickListener(new kk3(this, (byte) 12));
        FrameLayout.LayoutParams d = zdf.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f);
        int i = d.leftMargin;
        int i2 = this.v0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(textView, d);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.U1 = frameLayout;
        this.b.addView(frameLayout, zdf.d(-1, 100.0f, 80, 6.0f, 0.0f, 6.0f, 0.0f));
        W0();
    }

    public static void V0(e eVar, ko7 ko7Var, b24 b24Var) {
        long currentTimeMillis = System.currentTimeMillis();
        TL_chatlists.TL_chatlists_getExportedInvites tL_chatlists_getExportedInvites = new TL_chatlists.TL_chatlists_getExportedInvites();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = ko7Var.a;
        eVar.getConnectionsManager().sendRequest(tL_chatlists_getExportedInvites, new cv0(eVar, ko7Var, b24Var, currentTimeMillis, (byte) 1));
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        om4 om4Var = new om4(this);
        this.V1 = om4Var;
        return om4Var;
    }

    @Override
    public final CharSequence E0() {
        return U0(null);
    }

    @Override
    public final void K0(l4b l4bVar) {
        bn9 bn9Var = this.m1;
        bn9Var.setOverScrollMode(2);
        bn9Var.setOnItemClickListener(new t(this, (byte) 28));
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        pg3Var.o(i83.h);
        pg3Var.n(350L);
        bn9Var.setItemAnimator(pg3Var);
    }

    public final void T0() {
        ko7 ko7Var;
        e eVar;
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            ko7Var = this.S1;
            int size = ko7Var.h.size();
            eVar = this.q1;
            if (i >= size) {
                break;
            }
            long longValue = ((Long) ko7Var.h.get(i)).longValue();
            if (longValue < 0 && bn4.q0(eVar.getMessagesController().M0(Long.valueOf(-longValue)))) {
                arrayList.add(eVar.getMessagesController().j1(longValue));
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            dismiss();
            eVar.presentFragment(new zl4(ko7Var, null));
            return;
        }
        TL_chatlists.TL_chatlists_exportChatlistInvite tL_chatlists_exportChatlistInvite = new TL_chatlists.TL_chatlists_exportChatlistInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = ko7Var.a;
        tL_chatlists_exportChatlistInvite.peers = arrayList;
        tL_chatlists_exportChatlistInvite.title = "";
        eVar.getConnectionsManager().sendRequest(tL_chatlists_exportChatlistInvite, new uf(this, (byte) 27));
    }

    public final CharSequence U0(h7b h7bVar) {
        Object obj;
        Paint.FontMetricsInt fontMetricsInt;
        ko7 ko7Var = this.S1;
        if (ko7Var != null) {
            if (h7bVar == null) {
                fontMetricsInt = null;
            } else {
                fontMetricsInt = h7bVar.getPaint().getFontMetricsInt();
            }
            obj = ug7.H5(m14.m(new SpannableStringBuilder(ko7Var.b), fontMetricsInt, false, null, 0), ko7Var.c, fontMetricsInt, false);
        } else {
            obj = "";
        }
        return on6.V(null, null, 2131750597, obj);
    }

    public final void W0() {
        int i;
        int i2;
        ArrayList arrayList = this.T1;
        if (arrayList.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        this.W1.setVisibility(i);
        int M = cm.M(6.0f);
        int M2 = cm.M(6.0f);
        if (arrayList.isEmpty()) {
            i2 = cm.M(68.0f);
        } else {
            i2 = 0;
        }
        this.m1.setPadding(M, 0, M2, i2);
    }

    public final void X0(boolean z) {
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
            arrayList2.add(tm4.d(null));
            arrayList2.add(new na(8, false));
            for (int i = 0; i < arrayList3.size(); i++) {
                ?? naVar2 = new na(7, false);
                naVar2.m = (TL_chatlists.TL_exportedChatlistInvite) arrayList3.get(i);
                arrayList2.add(naVar2);
            }
        }
        om4 om4Var = this.V1;
        if (om4Var != null) {
            if (z) {
                om4Var.E(arrayList, arrayList2);
            } else {
                this.m1.getAdapter().f();
            }
        }
    }

    @Override
    public final void k0() {
        int v0;
        super.k0();
        try {
            if (this.I0 == this.R1 && (v0 = j6c.v0(null, j6c.b5, false)) != this.I0) {
                E(v0);
                this.R1 = this.I0;
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
