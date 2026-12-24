package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tlgen.TLMethod_chatlists_exportChatlistInvite;
import org.telegram.tlgen.TLMethod_chatlists_getExportedInvites;
import org.telegram.tlgen.TLMethod_messages_updateDialogFilter;
import org.telegram.tlgen.TLMethod_messages_updateDialogFiltersOrder;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
public final class go4 extends e {
    public int H;
    public int I;
    public ArrayList J;
    public ArrayList K;
    public final LongSparseIntArray L;
    public wn4 M;
    public xn4 N;
    public bo4 O;
    public final ArrayList P;
    public int Q;
    public boolean R;
    public final ArrayList S;
    public final ArrayList T;
    public float U;
    public ws5 V;
    public boolean W;
    public be4 X;
    public int Y;
    public int Z;
    public ew a;
    public int a0;
    public do4 b;
    public y4b c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final vp7 r;
    public boolean s;
    public boolean w;
    public CharSequence x;
    public boolean y;

    public go4(vp7 vp7Var, ArrayList arrayList) {
        super(null);
        vp7 vp7Var2;
        this.d = -1;
        this.y = true;
        this.P = new ArrayList();
        this.S = new ArrayList();
        this.T = new ArrayList();
        this.U = -5.0f;
        this.r = vp7Var;
        if (vp7Var == null) {
            vp7 vp7Var3 = new vp7();
            this.r = vp7Var3;
            vp7Var3.a = 2;
            while (true) {
                Object obj = getMessagesController().O0.get(this.r.a);
                vp7Var2 = this.r;
                if (obj == null) {
                    break;
                }
                vp7Var2.a++;
            }
            vp7Var2.b = "";
            vp7Var2.m = (int) (Math.random() * 8.0d);
            this.s = true;
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(cn.M(17.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r.b);
        this.x = spannableStringBuilder;
        CharSequence m = u24.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.x = m;
        this.x = fi7.O5(m, this.r.c, textPaint.getFontMetricsInt(), false);
        boolean z = !this.r.n;
        this.y = z;
        rn.r(this.currentAccount, z);
        vp7 vp7Var4 = this.r;
        this.H = vp7Var4.g;
        this.I = vp7Var4.m;
        ArrayList arrayList2 = new ArrayList(this.r.h);
        this.J = arrayList2;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        this.K = new ArrayList(this.r.i);
        this.L = this.r.j.clone();
    }

    public static void D0(vp7 vp7Var, int i, String str, ArrayList arrayList, boolean z, int i2, ArrayList arrayList2, ArrayList arrayList3, boolean z2, boolean z3, boolean z4, boolean z5, e eVar, Runnable runnable) {
        if (vp7Var.g != i || z4) {
            vp7Var.e = -1;
            if (z5) {
                vp7Var.d = -1;
            }
        }
        vp7Var.g = i;
        vp7Var.b = str;
        vp7Var.c = arrayList;
        vp7Var.m = i2;
        vp7Var.i = arrayList3;
        vp7Var.h = arrayList2;
        vp7Var.n = z;
        if (z2) {
            pq7 messagesController = eVar.getMessagesController();
            HashSet hashSet = messagesController.u4;
            ArrayList arrayList4 = messagesController.L0;
            if (z3) {
                int size = arrayList4.size();
                int i3 = 254;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 = Math.min(i3, ((vp7) messagesController.L0.get(i4)).f);
                }
                vp7Var.f = i3 - 1;
                boolean d = ((vp7) messagesController.L0.get(0)).d();
                ArrayList arrayList5 = messagesController.L0;
                if (d) {
                    arrayList5.add(1, vp7Var);
                } else {
                    arrayList5.add(0, vp7Var);
                }
            } else {
                int size2 = arrayList4.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size2; i6++) {
                    i5 = Math.max(i5, ((vp7) messagesController.L0.get(i6)).f);
                }
                vp7Var.f = i5 + 1;
                messagesController.L0.add(vp7Var);
            }
            messagesController.O0.put(vp7Var.a, vp7Var);
            int i7 = vp7Var.a;
            if (i7 != 0 && hashSet.remove(Integer.valueOf(i7))) {
                messagesController.P4();
            }
            if (hashSet.contains(0)) {
                messagesController.m5(null);
            }
            if (messagesController.L0.size() == 1 && yxa.m(messagesController.currentAccount) != 5) {
                yxa.n1 = 5;
                a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", yxa.n1).apply();
            }
            messagesController.u3();
        } else {
            eVar.getMessagesController().K3(vp7Var);
        }
        et7 messagesStorage = eVar.getMessagesStorage();
        messagesStorage.a.b(new f57(messagesStorage, vp7Var, z3, (byte) 6));
        if (z3) {
            TLMethod_messages_updateDialogFiltersOrder tLMethod_messages_updateDialogFiltersOrder = new TLMethod_messages_updateDialogFiltersOrder();
            ArrayList U0 = eVar.getMessagesController().U0();
            int size3 = U0.size();
            for (int i8 = 0; i8 < size3; i8 = yz6.e(((vp7) U0.get(i8)).a, i8, 1, tLMethod_messages_updateDialogFiltersOrder.order)) {
            }
            eVar.getConnectionsManager().sendRequest(tLMethod_messages_updateDialogFiltersOrder, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void F0(TLRPC.TL_error tL_error, e eVar, d61 d61Var) {
        if (tL_error != null && !TextUtils.isEmpty(tL_error.text)) {
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                new rh6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("PEERS_LIST_EMPTY".equals(tL_error.text)) {
                xyb.v(null, 2131750571, d61Var, null);
            } else if ("USER_CHANNELS_TOO_MUCH".equals(tL_error.text)) {
                xyb.v(null, 2131750570, d61Var, null);
            } else if ("CHANNELS_TOO_MUCH".equals(tL_error.text)) {
                new rh6(5, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                new rh6(12, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                new rh6(13, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("INVITE_SLUG_EXPIRED".equals(tL_error.text)) {
                xyb.v(null, 2131747775, d61Var, null);
            } else if ("FILTER_INCLUDE_TOO_MUCH".equals(tL_error.text)) {
                new rh6(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("DIALOG_FILTERS_TOO_MUCH".equals(tL_error.text)) {
                new rh6(3, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else {
                xyb.v(null, 2131743325, d61Var, null);
            }
        }
    }

    public static void H0(final vp7 vp7Var, final int i, final String str, final ArrayList arrayList, final boolean z, final int i2, final ArrayList arrayList2, final ArrayList arrayList3, LongSparseIntArray longSparseIntArray, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final e eVar, final Runnable runnable) {
        ArrayList<TLRPC.InputPeer> arrayList4;
        ArrayList arrayList5;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        ef efVar = null;
        int i3 = 3;
        int i4 = 0;
        if (z6) {
            ef efVar2 = new ef(3, null, eVar.getParentActivity());
            efVar2.m0 = false;
            efVar2.show();
            efVar = efVar2;
        }
        TLMethod_messages_updateDialogFilter tLMethod_messages_updateDialogFilter = new TLMethod_messages_updateDialogFilter();
        tLMethod_messages_updateDialogFilter.id = vp7Var.a;
        TLRPC.TL_dialogFilter tL_dialogFilter = new TLRPC.TL_dialogFilter();
        tLMethod_messages_updateDialogFilter.filter = tL_dialogFilter;
        int i5 = pq7.A5;
        tL_dialogFilter.contacts = (i & 1) != 0;
        tL_dialogFilter.non_contacts = (i & 2) != 0;
        tL_dialogFilter.groups = (i & 4) != 0;
        tL_dialogFilter.broadcasts = (i & 8) != 0;
        tL_dialogFilter.bots = (i & 16) != 0;
        tL_dialogFilter.exclude_muted = (i & 32) != 0;
        tL_dialogFilter.exclude_read = (i & 64) != 0;
        tL_dialogFilter.exclude_archived = (i & 128) != 0;
        tL_dialogFilter.id = vp7Var.a;
        tL_dialogFilter.title = new TLRPC.TL_textWithEntities();
        TLRPC.DialogFilter dialogFilter = tLMethod_messages_updateDialogFilter.filter;
        TLRPC.TL_textWithEntities tL_textWithEntities = dialogFilter.title;
        tL_textWithEntities.text = str;
        tL_textWithEntities.entities = arrayList;
        dialogFilter.title_noanimate = z;
        int i6 = dialogFilter.flags;
        if (i2 < 0) {
            dialogFilter.flags = i6 & (-134217729);
            dialogFilter.color = 0;
        } else {
            dialogFilter.flags = i6 | 134217728;
            dialogFilter.color = i2;
        }
        pq7 messagesController = eVar.getMessagesController();
        ArrayList arrayList6 = new ArrayList();
        if (longSparseIntArray.size() != 0) {
            int size = longSparseIntArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                long keyAt = longSparseIntArray.keyAt(i7);
                if (!km3.B(keyAt)) {
                    arrayList6.add(Long.valueOf(keyAt));
                }
            }
            Collections.sort(arrayList6, new fn4(longSparseIntArray, (byte) 0));
        }
        int i8 = 0;
        while (i8 < i3) {
            TLRPC.DialogFilter dialogFilter2 = tLMethod_messages_updateDialogFilter.filter;
            if (i8 == 0) {
                arrayList4 = dialogFilter2.include_peers;
                arrayList5 = arrayList2;
            } else if (i8 == 1) {
                arrayList4 = dialogFilter2.exclude_peers;
                arrayList5 = arrayList3;
            } else {
                arrayList4 = dialogFilter2.pinned_peers;
                arrayList5 = arrayList6;
            }
            int size2 = arrayList5.size();
            while (i4 < size2) {
                ArrayList arrayList7 = arrayList5;
                Long l = (Long) arrayList7.get(i4);
                ef efVar3 = efVar;
                int i9 = size2;
                long longValue = l.longValue();
                if ((i8 != 0 || longSparseIntArray.indexOfKey(longValue) < 0) && !km3.B(longValue)) {
                    if (longValue > 0) {
                        TLRPC.User a2 = messagesController.a2(l);
                        if (a2 != null) {
                            TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                            tL_inputPeerUser.user_id = longValue;
                            tL_inputPeerUser.access_hash = a2.access_hash;
                            arrayList4.add(tL_inputPeerUser);
                        }
                    } else {
                        long j = -longValue;
                        TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
                        if (N0 != null) {
                            if (hh2.T(N0)) {
                                TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
                                tL_inputPeerChannel.channel_id = j;
                                tL_inputPeerChannel.access_hash = N0.access_hash;
                                arrayList4.add(tL_inputPeerChannel);
                            } else {
                                TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
                                tL_inputPeerChat.chat_id = j;
                                arrayList4.add(tL_inputPeerChat);
                            }
                        }
                    }
                }
                i4++;
                efVar = efVar3;
                size2 = i9;
                arrayList5 = arrayList7;
            }
            i8++;
            i3 = 3;
            i4 = 0;
        }
        final ef efVar4 = efVar;
        eVar.getConnectionsManager().sendRequest(tLMethod_messages_updateDialogFilter, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                final boolean z7 = z6;
                final ef efVar5 = efVar4;
                final vp7 vp7Var2 = vp7Var;
                final int i10 = i;
                final String str2 = str;
                final ArrayList arrayList8 = arrayList;
                final boolean z8 = z;
                final int i11 = i2;
                final ArrayList arrayList9 = arrayList2;
                final ArrayList arrayList10 = arrayList3;
                final boolean z9 = z2;
                final boolean z10 = z3;
                final boolean z11 = z4;
                final boolean z12 = z5;
                final e eVar2 = eVar;
                final Runnable runnable2 = runnable;
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z13 = z7;
                        Runnable runnable3 = runnable2;
                        if (z13) {
                            ef efVar6 = efVar5;
                            if (efVar6 != null) {
                                try {
                                    efVar6.dismiss();
                                } catch (Exception e) {
                                    tk4.g(e, true);
                                }
                            }
                            go4.D0(vp7Var2, i10, str2, arrayList8, z8, i11, arrayList9, arrayList10, z9, z10, z11, z12, eVar2, runnable3);
                        } else if (runnable3 != null) {
                            runnable3.run();
                        }
                    }
                });
            }
        });
        if (z6) {
            return;
        }
        D0(vp7Var, i, str, arrayList, z, i2, arrayList2, arrayList3, z2, z3, z4, z5, eVar, null);
    }

    public static CharSequence M0(int i, String str, boolean z) {
        Context context;
        if (i >= 0) {
            SharedPreferences f1 = pq7.f1();
            if (!f1.getBoolean("n_" + i, false) && (context = a.b) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.append((CharSequence) "  ");
                SpannableString spannableString = new SpannableString("NEW");
                if (z) {
                    Drawable e = y50.e(context, 2131232284);
                    e.setBounds(0, -cn.M(8.0f), e.getIntrinsicWidth(), e.getIntrinsicHeight() - cn.M(8.0f));
                    spannableString.setSpan(new ImageSpan(e, 0), 0, spannableString.length(), 33);
                } else {
                    Drawable e2 = y50.e(context, 2131232282);
                    Drawable e3 = y50.e(context, 2131232283);
                    int v0 = l8c.v0(null, l8c.Ci, false);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    e2.setColorFilter(new PorterDuffColorFilter(v0, mode));
                    e3.setColorFilter(new PorterDuffColorFilter(l8c.v0(null, l8c.Bi, false), mode));
                    sr2 sr2Var = new sr2(e2, e3);
                    sr2Var.setBounds(0, 0, sr2Var.getIntrinsicWidth(), sr2Var.getIntrinsicHeight());
                    spannableString.setSpan(new ImageSpan(sr2Var, 0), 0, spannableString.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
                return spannableStringBuilder;
            }
        }
        return str;
    }

    public static boolean q0(TLRPC.Chat chat) {
        if (!hh2.y(3, chat)) {
            if (!hh2.t0(chat) || chat.join_request) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean u0(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            co[] coVarArr = (co[]) spanned.getSpans(0, spanned.length(), co.class);
            if (coVarArr != null && coVarArr.length > 0) {
                return true;
            }
        }
        return false;
    }

    public final void A0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite == null) {
            return;
        }
        int i = 0;
        while (true) {
            arrayList = this.P;
            if (i < arrayList.size()) {
                if (TextUtils.equals(((TL_chatlists.TL_exportedChatlistInvite) arrayList.get(i)).url, tL_exportedChatlistInvite.url)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i < 0) {
            arrayList.add(tL_exportedChatlistInvite);
        } else {
            arrayList.set(i, tL_exportedChatlistInvite);
        }
        K0();
    }

    public final void B0(int i, boolean z) {
        vp7 vp7Var;
        if (!this.W && (vp7Var = this.r) != null && vp7Var.c() && vp7Var.e()) {
            this.W = true;
            this.X = new be4(this, z, i, (byte) 1);
            if (getLayoutContainer() != null) {
                this.X.run();
                this.X = null;
            }
        }
    }

    public final void C0(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        int size;
        int i;
        if (arrayList != null) {
            i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (!arrayList2.contains(arrayList.get(i2))) {
                    i++;
                }
            }
            size = 0;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                if (!arrayList.contains(arrayList2.get(i3))) {
                    size++;
                }
            }
        } else {
            size = arrayList2.size();
            i = 0;
        }
        if (z) {
            if (size > 0 && size > i) {
                B0(size, true);
            } else if (i > 0) {
                B0(i, false);
            }
        } else if (size > 0) {
            B0(size, false);
        }
    }

    public final void E0() {
        ws5 ws5Var = this.V;
        if (ws5Var != null) {
            ws5Var.f(true);
            this.V = null;
        }
        G0(new in4(this, (byte) 0), true);
    }

    public final void G0(Runnable runnable, boolean z) {
        CharSequence[] charSequenceArr = {this.x};
        H0(this.r, this.H, charSequenceArr[0].toString(), getMediaDataController().Z(charSequenceArr, false, true), !this.y, this.I, this.J, this.K, this.L, this.s, false, this.h, true, z, this, new ln4(this, runnable, (byte) 1));
    }

    public final void I0(boolean z) {
        ArrayList arrayList;
        if (z) {
            arrayList = this.J;
        } else {
            arrayList = this.K;
        }
        UsersSelectActivity usersSelectActivity = new UsersSelectActivity(this.H, arrayList, z);
        usersSelectActivity.J = this.r.c();
        usersSelectActivity.n = new t71((byte) 6, this, z);
        presentFragment(usersSelectActivity);
    }

    public final void J0(yn4 yn4Var, CharSequence charSequence, Object obj, boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        ef efVar = alertDialog$Builder.a;
        if (z) {
            efVar.V = xo6.M0(2131750630, null);
            if (obj instanceof String) {
                efVar.X = xo6.a0(null, null, 2131750631, charSequence);
            } else if (obj instanceof TLRPC.User) {
                efVar.X = xo6.a0(null, null, 2131750629, charSequence);
            } else {
                efVar.X = xo6.a0(null, null, 2131750632, charSequence);
            }
        } else {
            efVar.V = xo6.M0(2131750635, null);
            if (obj instanceof String) {
                efVar.X = xo6.a0(null, null, 2131750636, charSequence);
            } else if (obj instanceof TLRPC.User) {
                efVar.X = xo6.a0(null, null, 2131750634, charSequence);
            } else {
                efVar.X = xo6.a0(null, null, 2131750637, charSequence);
            }
        }
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        alertDialog$Builder.j(xo6.M0(2131744305, null), new wi(this, yn4Var, z, (byte) 8));
        showDialog(efVar);
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            n9c.X(textView, l8c.k7, null);
        }
    }

    public final void K0() {
        String str;
        int i;
        String M0;
        int size;
        ArrayList arrayList;
        int size2;
        ArrayList arrayList2;
        int i2;
        ArrayList arrayList3 = this.S;
        arrayList3.clear();
        ArrayList arrayList4 = this.T;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        String M02 = xo6.M0(2131750656, null);
        if (u0(this.x)) {
            if (this.y) {
                i2 = 2131750658;
            } else {
                i2 = 2131750657;
            }
            str = xo6.M0(i2, null);
        } else {
            str = null;
        }
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final go4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                go4 go4Var = this.b;
                switch (b) {
                    case 0:
                        go4Var.y0();
                        return;
                    case 1:
                        go4Var.I0(true);
                        return;
                    case 2:
                        go4Var.e = true;
                        go4Var.K0();
                        return;
                    case 3:
                        go4Var.I0(false);
                        return;
                    case 4:
                        go4Var.f = true;
                        go4Var.K0();
                        return;
                    default:
                        vp7 vp7Var = go4Var.r;
                        if (vp7Var != null && vp7Var.c()) {
                            nw4.X0(go4Var, vp7Var.a, new hn4(go4Var, (byte) 0));
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(go4Var.getParentActivity());
                        String M03 = xo6.M0(2131750713, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M03;
                        efVar.X = xo6.M0(2131750712, null);
                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                        alertDialog$Builder.j(xo6.M0(2131751521, null), new en4(go4Var, (byte) 2));
                        go4Var.showDialog(efVar);
                        TextView textView = (TextView) efVar.d(-1);
                        if (textView != null) {
                            n9c.X(textView, l8c.k7, null);
                            return;
                        }
                        return;
                }
            }
        };
        ?? naVar = new na(11, false);
        naVar.d = M02;
        naVar.e = str;
        naVar.c = onClickListener;
        arrayList4.add(naVar);
        this.d = arrayList4.size();
        arrayList4.add(new na(2, false));
        arrayList4.add(yn4.d(null));
        String M03 = xo6.M0(2131750696, null);
        ?? naVar2 = new na(0, false);
        naVar2.d = M03;
        arrayList4.add(naVar2);
        yn4 b = yn4.b(2131232036, xo6.M0(2131750736, null), false);
        b.c = new View.OnClickListener(this) {
            public final go4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                go4 go4Var = this.b;
                switch (b2) {
                    case 0:
                        go4Var.y0();
                        return;
                    case 1:
                        go4Var.I0(true);
                        return;
                    case 2:
                        go4Var.e = true;
                        go4Var.K0();
                        return;
                    case 3:
                        go4Var.I0(false);
                        return;
                    case 4:
                        go4Var.f = true;
                        go4Var.K0();
                        return;
                    default:
                        vp7 vp7Var = go4Var.r;
                        if (vp7Var != null && vp7Var.c()) {
                            nw4.X0(go4Var, vp7Var.a, new hn4(go4Var, (byte) 0));
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(go4Var.getParentActivity());
                        String M032 = xo6.M0(2131750713, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M032;
                        efVar.X = xo6.M0(2131750712, null);
                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                        alertDialog$Builder.j(xo6.M0(2131751521, null), new en4(go4Var, (byte) 2));
                        go4Var.showDialog(efVar);
                        TextView textView = (TextView) efVar.d(-1);
                        if (textView != null) {
                            n9c.X(textView, l8c.k7, null);
                            return;
                        }
                        return;
                }
            }
        };
        arrayList4.add(b);
        int i3 = this.H;
        int i4 = pq7.A5;
        if ((i3 & 1) != 0) {
            arrayList4.add(yn4.c(1, xo6.M0(2131750714, null), "contacts", true));
        }
        if ((this.H & 2) != 0) {
            arrayList4.add(yn4.c(2, xo6.M0(2131750641, null), "non_contacts", true));
        }
        if ((this.H & 4) != 0) {
            arrayList4.add(yn4.c(4, xo6.M0(2131750697, null), "groups", true));
        }
        if ((this.H & 8) != 0) {
            arrayList4.add(yn4.c(8, xo6.M0(2131750723, null), "channels", true));
        }
        if ((this.H & 16) != 0) {
            arrayList4.add(yn4.c(16, xo6.M0(2131750724, null), "bots", true));
        }
        int i5 = 5;
        if (!this.J.isEmpty()) {
            if (!this.e && this.J.size() >= 8) {
                size2 = Math.min(5, this.J.size());
            } else {
                size2 = this.J.size();
            }
            int i6 = 0;
            while (true) {
                arrayList2 = this.J;
                if (i6 >= size2) {
                    break;
                }
                int i7 = i5;
                long longValue = ((Long) arrayList2.get(i6)).longValue();
                ?? naVar3 = new na(1, false);
                naVar3.g = true;
                naVar3.h = longValue;
                arrayList4.add(naVar3);
                i6++;
                i5 = i7;
            }
            i = i5;
            if (size2 != arrayList2.size()) {
                yn4 b2 = yn4.b(2131230875, xo6.G(this.J.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                b2.c = new View.OnClickListener(this) {
                    public final go4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b22 = r2;
                        go4 go4Var = this.b;
                        switch (b22) {
                            case 0:
                                go4Var.y0();
                                return;
                            case 1:
                                go4Var.I0(true);
                                return;
                            case 2:
                                go4Var.e = true;
                                go4Var.K0();
                                return;
                            case 3:
                                go4Var.I0(false);
                                return;
                            case 4:
                                go4Var.f = true;
                                go4Var.K0();
                                return;
                            default:
                                vp7 vp7Var = go4Var.r;
                                if (vp7Var != null && vp7Var.c()) {
                                    nw4.X0(go4Var, vp7Var.a, new hn4(go4Var, (byte) 0));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(go4Var.getParentActivity());
                                String M032 = xo6.M0(2131750713, null);
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = M032;
                                efVar.X = xo6.M0(2131750712, null);
                                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                alertDialog$Builder.j(xo6.M0(2131751521, null), new en4(go4Var, (byte) 2));
                                go4Var.showDialog(efVar);
                                TextView textView = (TextView) efVar.d(-1);
                                if (textView != null) {
                                    n9c.X(textView, l8c.k7, null);
                                    return;
                                }
                                return;
                        }
                    }
                };
                arrayList4.add(b2);
            }
        } else {
            i = 5;
        }
        arrayList4.add(yn4.d(xo6.M0(2131750695, null)));
        vp7 vp7Var = this.r;
        if (!vp7Var.c()) {
            String M04 = xo6.M0(2131750701, null);
            ?? naVar4 = new na(0, false);
            naVar4.d = M04;
            arrayList4.add(naVar4);
            yn4 b3 = yn4.b(2131232036, xo6.M0(2131750638, null), false);
            b3.c = new View.OnClickListener(this) {
                public final go4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b22 = r2;
                    go4 go4Var = this.b;
                    switch (b22) {
                        case 0:
                            go4Var.y0();
                            return;
                        case 1:
                            go4Var.I0(true);
                            return;
                        case 2:
                            go4Var.e = true;
                            go4Var.K0();
                            return;
                        case 3:
                            go4Var.I0(false);
                            return;
                        case 4:
                            go4Var.f = true;
                            go4Var.K0();
                            return;
                        default:
                            vp7 vp7Var2 = go4Var.r;
                            if (vp7Var2 != null && vp7Var2.c()) {
                                nw4.X0(go4Var, vp7Var2.a, new hn4(go4Var, (byte) 0));
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(go4Var.getParentActivity());
                            String M032 = xo6.M0(2131750713, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M032;
                            efVar.X = xo6.M0(2131750712, null);
                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                            alertDialog$Builder.j(xo6.M0(2131751521, null), new en4(go4Var, (byte) 2));
                            go4Var.showDialog(efVar);
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                n9c.X(textView, l8c.k7, null);
                                return;
                            }
                            return;
                    }
                }
            };
            arrayList4.add(b3);
            int i8 = this.H;
            int i9 = pq7.A5;
            if ((i8 & 32) != 0) {
                arrayList4.add(yn4.c(32, xo6.M0(2131750659, null), "muted", false));
            }
            if ((this.H & 64) != 0) {
                arrayList4.add(yn4.c(64, xo6.M0(2131750640, null), "read", false));
            }
            if ((this.H & 128) != 0) {
                arrayList4.add(yn4.c(128, xo6.M0(2131750727, null), "archived", false));
            }
            if (!this.K.isEmpty()) {
                if (!this.f && this.K.size() >= 8) {
                    size = Math.min(i, this.K.size());
                } else {
                    size = this.K.size();
                }
                int i10 = 0;
                while (true) {
                    arrayList = this.K;
                    if (i10 >= size) {
                        break;
                    }
                    long longValue2 = ((Long) arrayList.get(i10)).longValue();
                    ?? naVar5 = new na(1, false);
                    naVar5.g = false;
                    naVar5.h = longValue2;
                    arrayList4.add(naVar5);
                    i10++;
                }
                if (size != arrayList.size()) {
                    yn4 b4 = yn4.b(2131230875, xo6.G(this.K.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                    b4.c = new View.OnClickListener(this) {
                        public final go4 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b22 = r2;
                            go4 go4Var = this.b;
                            switch (b22) {
                                case 0:
                                    go4Var.y0();
                                    return;
                                case 1:
                                    go4Var.I0(true);
                                    return;
                                case 2:
                                    go4Var.e = true;
                                    go4Var.K0();
                                    return;
                                case 3:
                                    go4Var.I0(false);
                                    return;
                                case 4:
                                    go4Var.f = true;
                                    go4Var.K0();
                                    return;
                                default:
                                    vp7 vp7Var2 = go4Var.r;
                                    if (vp7Var2 != null && vp7Var2.c()) {
                                        nw4.X0(go4Var, vp7Var2.a, new hn4(go4Var, (byte) 0));
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(go4Var.getParentActivity());
                                    String M032 = xo6.M0(2131750713, null);
                                    ef efVar = alertDialog$Builder.a;
                                    efVar.V = M032;
                                    efVar.X = xo6.M0(2131750712, null);
                                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                                    alertDialog$Builder.j(xo6.M0(2131751521, null), new en4(go4Var, (byte) 2));
                                    go4Var.showDialog(efVar);
                                    TextView textView = (TextView) efVar.d(-1);
                                    if (textView != null) {
                                        n9c.X(textView, l8c.k7, null);
                                        return;
                                    }
                                    return;
                            }
                        }
                    };
                    arrayList4.add(b4);
                }
            }
            arrayList4.add(yn4.d(xo6.M0(2131750700, null)));
        }
        if (getMessagesController().s4 || !getUserConfig().p()) {
            arrayList4.add(new na(9, false));
            arrayList4.add(new na(10, false));
            arrayList4.add(yn4.d(xo6.M0(2131750539, null)));
        }
        ArrayList arrayList5 = this.P;
        if (arrayList5.isEmpty()) {
            String M05 = xo6.M0(2131750626, null);
            ?? naVar6 = new na(0, false);
            naVar6.d = M05;
            naVar6.f = true;
            arrayList4.add(naVar6);
            arrayList4.add(yn4.b(2131232045, xo6.M0(2131750625, null), false));
            arrayList4.add(yn4.d(xo6.M0(2131750666, null)));
        } else {
            String M06 = xo6.M0(2131750668, null);
            ?? naVar7 = new na(0, false);
            naVar7.d = M06;
            naVar7.f = true;
            arrayList4.add(naVar7);
            arrayList4.add(new na(8, false));
            for (int i11 = 0; i11 < arrayList5.size(); i11++) {
                ?? naVar8 = new na(7, false);
                naVar8.m = (TL_chatlists.TL_exportedChatlistInvite) arrayList5.get(i11);
                arrayList4.add(naVar8);
            }
            if (vp7Var.c()) {
                M0 = xo6.M0(2131750666, null);
            } else {
                M0 = xo6.M0(2131750667, null);
            }
            arrayList4.add(yn4.d(M0));
        }
        if (!this.s) {
            yn4 b5 = yn4.b(0, xo6.M0(2131750713, null), true);
            b5.c = new View.OnClickListener(this) {
                public final go4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b22 = r2;
                    go4 go4Var = this.b;
                    switch (b22) {
                        case 0:
                            go4Var.y0();
                            return;
                        case 1:
                            go4Var.I0(true);
                            return;
                        case 2:
                            go4Var.e = true;
                            go4Var.K0();
                            return;
                        case 3:
                            go4Var.I0(false);
                            return;
                        case 4:
                            go4Var.f = true;
                            go4Var.K0();
                            return;
                        default:
                            vp7 vp7Var2 = go4Var.r;
                            if (vp7Var2 != null && vp7Var2.c()) {
                                nw4.X0(go4Var, vp7Var2.a, new hn4(go4Var, (byte) 0));
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(go4Var.getParentActivity());
                            String M032 = xo6.M0(2131750713, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M032;
                            efVar.X = xo6.M0(2131750712, null);
                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                            alertDialog$Builder.j(xo6.M0(2131751521, null), new en4(go4Var, (byte) 2));
                            go4Var.showDialog(efVar);
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                n9c.X(textView, l8c.k7, null);
                                return;
                            }
                            return;
                    }
                }
            };
            arrayList4.add(b5);
            arrayList4.add(yn4.d(null));
        }
        do4 do4Var = this.b;
        if (do4Var != null) {
            do4Var.E(arrayList3, arrayList4);
        }
    }

    public final void L0() {
        int attachedScrapChildCount;
        View R;
        try {
            if (this.a != null) {
                int v0 = l8c.v0(null, l8c.s6, false);
                int v02 = l8c.v0(null, l8c.Rl, false);
                if (v0 != this.Z || v02 != this.a0) {
                    this.Z = v0;
                    this.a0 = v02;
                    for (int i = 0; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.a.getChildCount();
                        } else {
                            ew ewVar = this.a;
                            if (i == 1) {
                                attachedScrapChildCount = ewVar.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = ewVar.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = ewVar.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                R = this.a.getChildAt(i2);
                            } else {
                                ew ewVar2 = this.a;
                                if (i == 1) {
                                    R = ewVar2.Z(i2);
                                } else if (i == 2) {
                                    R = ewVar2.S(i2);
                                } else {
                                    R = ewVar2.R(i2);
                                }
                            }
                            if (R instanceof ewc) {
                                ewc ewcVar = (ewc) R;
                                ewcVar.e0 = true;
                                ewcVar.U = v0;
                                ewcVar.V = v02;
                                if (i != 0) {
                                    ((ewc) R).i(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.g6));
        hashSet.add(Integer.valueOf(l8c.di));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
    }

    @Override
    public final boolean canBeginSlide() {
        return r0(true);
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        boolean z = this.s;
        v4b v4bVar = this.simpleActionBar;
        vp7 vp7Var = this.r;
        if (z) {
            v4bVar.setTitle(xo6.M0(2131750651, null));
        } else {
            Paint.FontMetricsInt titleFontMetricsInt = v4bVar.getTitleFontMetricsInt();
            this.simpleActionBar.setTitle(fi7.O5(u24.m(vp7Var.b, titleFontMetricsInt, false, null, 0), vp7Var.c, titleFontMetricsInt, false));
            v4b v4bVar2 = this.simpleActionBar;
            if (v4bVar2 != null) {
                int i3 = 26;
                if (v4bVar2.getTitleTextView() != null) {
                    p5b titleTextView = this.simpleActionBar.getTitleTextView();
                    if (this.y) {
                        i = 0;
                    } else {
                        i = 26;
                    }
                    titleTextView.setEmojiCacheType(i);
                }
                if (this.simpleActionBar.getTitleTextView2() != null) {
                    p5b titleTextView2 = this.simpleActionBar.getTitleTextView2();
                    if (this.y) {
                        i3 = 0;
                    }
                    titleTextView2.setEmojiCacheType(i3);
                }
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new bl2(this, (byte) 17));
        v4b v4bVar3 = this.simpleActionBar;
        if (this.s) {
            i2 = 2131751676;
        } else {
            i2 = 2131745505;
        }
        this.c = v4bVar3.D(1, xo6.M0(i2, null), null, null);
        ac1 ac1Var = new ac1((byte) 2, context, this);
        this.fragmentView = ac1Var;
        ew ewVar = new ew((byte) 17, context, this);
        this.a = ewVar;
        ewVar.z1();
        this.a.setLayoutManager(new di6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        ac1Var.addView(this.a, mgf.c(-1.0f, -1));
        ew ewVar2 = this.a;
        do4 do4Var = new do4(this, context);
        this.b = do4Var;
        ewVar2.setAdapter(do4Var);
        this.a.setOnItemClickListener(new t(this, (byte) 28));
        this.a.setOnItemLongClickListener(new en4(this, (byte) 1));
        th3 th3Var = new th3();
        th3Var.m = false;
        th3Var.C = false;
        th3Var.o(m93.h);
        th3Var.n(350L);
        this.a.setItemAnimator(th3Var);
        this.a.setOnScrollListener(new bt2(this, (byte) 12));
        s0(false);
        if (!this.R && vp7Var != null && vp7Var.c()) {
            this.R = true;
            TLMethod_chatlists_getExportedInvites tLMethod_chatlists_getExportedInvites = new TLMethod_chatlists_getExportedInvites();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tLMethod_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = vp7Var.a;
            this.Q = getConnectionsManager().sendRequest(tLMethod_chatlists_getExportedInvites, new jn4(this, (byte) 0));
        }
        return this.fragmentView;
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        je2 je2Var = new je2(this, (byte) 4);
        arrayList.add(new p9c(this.a, 16, new Class[]{xr5.class, c5c.class, ewc.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
        arrayList.add(new p9c(this.a, 262144, new Class[]{c5c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.j7));
        arrayList.add(new p9c(this.a, 262144, new Class[]{c5c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.k6));
        arrayList.add(new p9c(this.a, 262144, new Class[]{c5c.class}, new String[]{"ImageView"}, (Drawable[]) null, (o9c) null, l8c.H6));
        arrayList.add(new p9c(this.a, 0, new Class[]{ewc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, je2Var, l8c.h6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        h04 h04Var;
        bo4 bo4Var = this.O;
        if (bo4Var != null && (h04Var = bo4Var.b) != null && h04Var.e) {
            if (z) {
                h04Var.m(true);
                return false;
            }
            return false;
        }
        return r0(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        K0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.Q != 0) {
            getConnectionsManager().cancelRequest(this.Q, true);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        bo4 bo4Var;
        View view = this.fragmentView;
        if (view != null && (bo4Var = this.O) != null && bo4Var.b.e) {
            view.requestLayout();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        K0();
        be4 be4Var = this.X;
        if (be4Var != null) {
            be4Var.run();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        h04 h04Var;
        int themedColor;
        try {
            super.onThemeColorsChanged();
            L0();
            try {
                bo4 bo4Var = this.O;
                if (bo4Var != null && (h04Var = bo4Var.b) != null && h04Var.getEditText() != null && (themedColor = getThemedColor(l8c.xi)) != this.Y) {
                    this.Y = themedColor;
                    this.O.b.getEditText().setEmojiColor(Integer.valueOf(themedColor));
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    public final boolean r0(boolean z) {
        if (this.c.x.f) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                boolean z2 = this.s;
                ef efVar = alertDialog$Builder.a;
                if (z2) {
                    efVar.V = xo6.M0(2131750706, null);
                    efVar.X = xo6.M0(2131750708, null);
                    alertDialog$Builder.j(xo6.M0(2131750707, null), new en4(this, (byte) 0));
                } else {
                    efVar.V = xo6.M0(2131750705, null);
                    efVar.X = xo6.M0(2131750709, null);
                    alertDialog$Builder.j(xo6.M0(2131754169, null), new en4(this, (byte) 3));
                }
                alertDialog$Builder.g(xo6.M0(2131747142, null), new en4(this, (byte) 4));
                showDialog(efVar);
            }
            return false;
        }
        return true;
    }

    public final void s0(boolean z) {
        boolean z2;
        boolean z3 = true;
        if (!TextUtils.isEmpty(this.x) && this.x.length() <= 12) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if ((this.H & pq7.B5) == 0 && this.J.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2 && !this.s) {
                this.h = false;
                vp7 vp7Var = this.r;
                if (vp7Var.h.size() != this.J.size()) {
                    this.h = true;
                }
                if (vp7Var.i.size() != this.K.size()) {
                    this.h = true;
                }
                if (vp7Var.m != this.I) {
                    this.h = true;
                }
                if (!this.h) {
                    Collections.sort(vp7Var.h);
                    Collections.sort(this.J);
                    if (!vp7Var.h.equals(this.J)) {
                        this.h = true;
                    }
                    Collections.sort(vp7Var.i);
                    Collections.sort(this.K);
                    if (!vp7Var.i.equals(this.K)) {
                        this.h = true;
                    }
                }
                if (vp7Var.n == (!this.y) && TextUtils.equals(vp7Var.b, this.x) && vp7Var.g == this.H) {
                    z3 = this.h;
                }
                z2 = z3;
            }
        }
        this.c.a(z2, z);
    }

    public final void t0() {
        String M0;
        if (this.s) {
            if (TextUtils.isEmpty(this.x) || !this.n) {
                int i = this.H;
                int i2 = pq7.B5;
                int i3 = i & i2;
                String str = "";
                if ((i3 & i2) == i2) {
                    if ((i & 64) != 0) {
                        M0 = xo6.M0(2131750653, null);
                    } else {
                        if ((i & 32) != 0) {
                            M0 = xo6.M0(2131750654, null);
                        }
                        M0 = "";
                    }
                } else if ((i3 & 1) != 0) {
                    if ((i3 & (-2)) == 0) {
                        M0 = xo6.M0(2131750714, null);
                    }
                    M0 = "";
                } else if ((i3 & 2) != 0) {
                    if ((i3 & (-3)) == 0) {
                        M0 = xo6.M0(2131750641, null);
                    }
                    M0 = "";
                } else if ((i3 & 4) != 0) {
                    if ((i3 & (-5)) == 0) {
                        M0 = xo6.M0(2131750697, null);
                    }
                    M0 = "";
                } else if ((i3 & 16) != 0) {
                    if ((i3 & (-17)) == 0) {
                        M0 = xo6.M0(2131750724, null);
                    }
                    M0 = "";
                } else {
                    if ((i3 & 8) != 0 && (i3 & (-9)) == 0) {
                        M0 = xo6.M0(2131750723, null);
                    }
                    M0 = "";
                }
                if (M0.length() <= 12) {
                    str = M0;
                }
                this.x = str;
                wn4 wn4Var = this.M;
                if (wn4Var != null) {
                    wn4Var.e(co.cloneSpans(str, -1, wn4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                }
                vp9 N = this.a.N(this.d);
                if (N != null) {
                    this.b.y(N);
                }
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0() {
        cx2 cx2Var;
        pq7 messagesController = getMessagesController();
        vp7 vp7Var = this.r;
        messagesController.D5(vp7Var);
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        for (int i = 0; i < vp7Var.h.size(); i++) {
            long longValue = ((Long) vp7Var.h.get(i)).longValue();
            if (longValue < 0 && q0(getMessagesController().N0(Long.valueOf(-longValue)))) {
                arrayList.add(getMessagesController().m1(longValue));
            }
        }
        if (getUserConfig().p()) {
            cx2Var = getMessagesController().r4.r1;
        } else {
            cx2Var = getMessagesController().r4.q1;
        }
        if (arrayList.size() > cx2Var.f()) {
            showDialog(new rh6(4, this.currentAccount, null, getParentActivity(), this));
        } else if (!arrayList.isEmpty()) {
            TLMethod_chatlists_exportChatlistInvite tLMethod_chatlists_exportChatlistInvite = new TLMethod_chatlists_exportChatlistInvite();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tLMethod_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = vp7Var.a;
            tLMethod_chatlists_exportChatlistInvite.peers = arrayList;
            tLMethod_chatlists_exportChatlistInvite.title = "";
            getConnectionsManager().sendRequest(tLMethod_chatlists_exportChatlistInvite, new jn4(this, (byte) 1));
        } else {
            dn4 dn4Var = new dn4(vp7Var, null);
            dn4Var.y = new hn4(this, (byte) 3);
            dn4Var.x = new hn4(this, (byte) 4);
            presentFragment(dn4Var);
        }
    }

    public final void x0() {
        if (this.w) {
            this.w = false;
            Paint.FontMetricsInt titleFontMetricsInt = this.simpleActionBar.getTitleFontMetricsInt();
            vp7 vp7Var = this.r;
            Spannable O5 = fi7.O5(u24.m(vp7Var.b, titleFontMetricsInt, false, null, 0), vp7Var.c, titleFontMetricsInt, false);
            v4b v4bVar = this.simpleActionBar;
            v4bVar.getClass();
            m93 m93Var = m93.h;
            if (!v4bVar.N()) {
                v4bVar.setTitle(O5);
                return;
            } else {
                v4bVar.c.f(O5, true, 220L, m93Var);
                return;
            }
        }
        finishFragment();
    }

    public final void y0() {
        int i;
        int i2;
        this.y = !this.y;
        xn4 xn4Var = this.N;
        if (xn4Var != null) {
            nk nkVar = xn4Var.r;
            String str = null;
            if (u0(this.x)) {
                if (this.y) {
                    i2 = 2131750658;
                } else {
                    i2 = 2131750657;
                }
                str = xo6.M0(i2, null);
            }
            nkVar.setText(str);
        }
        rn.r(this.currentAccount, this.y);
        s0(true);
        v4b v4bVar = this.simpleActionBar;
        if (v4bVar != null) {
            int i3 = 26;
            if (v4bVar.getTitleTextView() != null) {
                p5b titleTextView = this.simpleActionBar.getTitleTextView();
                if (this.y) {
                    i = 0;
                } else {
                    i = 26;
                }
                titleTextView.setEmojiCacheType(i);
            }
            if (this.simpleActionBar.getTitleTextView2() != null) {
                p5b titleTextView2 = this.simpleActionBar.getTitleTextView2();
                if (this.y) {
                    i3 = 0;
                }
                titleTextView2.setEmojiCacheType(i3);
            }
        }
    }

    public final void z0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite != null) {
            int i = 0;
            while (true) {
                arrayList = this.P;
                if (i < arrayList.size()) {
                    if (TextUtils.equals(((TL_chatlists.TL_exportedChatlistInvite) arrayList.get(i)).url, tL_exportedChatlistInvite.url)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                arrayList.remove(i);
                if (arrayList.isEmpty()) {
                    vp7 vp7Var = this.r;
                    int i2 = vp7Var.g;
                    int i3 = pq7.A5;
                    vp7Var.g = i2 & (-513);
                }
                K0();
            }
        }
    }
}
