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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
public final class gi4 extends e {
    public int E;
    public int F;
    public ArrayList G;
    public ArrayList H;
    public final LongSparseIntArray I;
    public uh4 J;
    public vh4 K;
    public bi4 L;
    public final ArrayList M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final ArrayList Q;
    public float R;
    public ek5 S;
    public boolean T;
    public u84 U;
    public int V;
    public int W;
    public int X;
    public ru a;
    public di4 b;
    public dra c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final eg7 r;
    public boolean s;
    public boolean w;
    public CharSequence x;
    public boolean y;

    public gi4(eg7 eg7Var, ArrayList arrayList) {
        super(null);
        eg7 eg7Var2;
        this.d = -1;
        this.y = true;
        this.M = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = -5.0f;
        this.r = eg7Var;
        if (eg7Var == null) {
            eg7 eg7Var3 = new eg7();
            this.r = eg7Var3;
            eg7Var3.a = 2;
            while (true) {
                Object obj = getMessagesController().J0.get(this.r.a);
                eg7Var2 = this.r;
                if (obj == null) {
                    break;
                }
                eg7Var2.a++;
            }
            eg7Var2.b = "";
            eg7Var2.m = (int) (Math.random() * 8.0d);
            this.s = true;
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(ol.M(17.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r.b);
        this.x = spannableStringBuilder;
        CharSequence m = sx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.x = m;
        this.x = s87.B5(m, this.r.c, textPaint.getFontMetricsInt(), false);
        boolean z = !this.r.n;
        this.y = z;
        dm.r(this.currentAccount, z);
        eg7 eg7Var4 = this.r;
        this.E = eg7Var4.g;
        this.F = eg7Var4.m;
        ArrayList arrayList2 = new ArrayList(this.r.h);
        this.G = arrayList2;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        this.H = new ArrayList(this.r.i);
        this.I = this.r.j.clone();
    }

    public static CharSequence E0(int i, String str, boolean z) {
        Context context;
        if (i >= 0) {
            SharedPreferences e1 = yg7.e1();
            if (!e1.getBoolean("n_" + i, false) && (context = a.b) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.append((CharSequence) "  ");
                SpannableString spannableString = new SpannableString("NEW");
                if (z) {
                    Drawable e = z00.e(context, 2131232277);
                    e.setBounds(0, -ol.M(8.0f), e.getIntrinsicWidth(), e.getIntrinsicHeight() - ol.M(8.0f));
                    spannableString.setSpan(new ImageSpan(e, 0), 0, spannableString.length(), 33);
                } else {
                    Drawable e2 = z00.e(context, 2131232275);
                    Drawable e3 = z00.e(context, 2131232276);
                    int w0 = wtb.w0(null, wtb.Ki, false);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    e2.setColorFilter(new PorterDuffColorFilter(w0, mode));
                    e3.setColorFilter(new PorterDuffColorFilter(wtb.w0(null, wtb.Ji, false), mode));
                    po2 po2Var = new po2(e2, e3);
                    po2Var.setBounds(0, 0, po2Var.getIntrinsicWidth(), po2Var.getIntrinsicHeight());
                    spannableString.setSpan(new ImageSpan(po2Var, 0), 0, spannableString.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
                return spannableStringBuilder;
            }
        }
        return str;
    }

    public static boolean j0(TLRPC.Chat chat) {
        if (!ne2.y(3, chat)) {
            if (!ne2.t0(chat) || chat.join_request) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean n0(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            om[] omVarArr = (om[]) spanned.getSpans(0, spanned.length(), om.class);
            if (omVarArr != null && omVarArr.length > 0) {
                return true;
            }
        }
        return false;
    }

    public static void v0(eg7 eg7Var, int i, String str, ArrayList arrayList, boolean z, int i2, ArrayList arrayList2, ArrayList arrayList3, boolean z2, boolean z3, boolean z4, boolean z5, e eVar, Runnable runnable) {
        if (eg7Var.g != i || z4) {
            eg7Var.e = -1;
            if (z5) {
                eg7Var.d = -1;
            }
        }
        eg7Var.g = i;
        eg7Var.b = str;
        eg7Var.c = arrayList;
        eg7Var.m = i2;
        eg7Var.i = arrayList3;
        eg7Var.h = arrayList2;
        eg7Var.n = z;
        if (z2) {
            yg7 messagesController = eVar.getMessagesController();
            HashSet hashSet = messagesController.o4;
            ArrayList arrayList4 = messagesController.G0;
            if (z3) {
                int size = arrayList4.size();
                int i3 = 254;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 = Math.min(i3, ((eg7) messagesController.G0.get(i4)).f);
                }
                eg7Var.f = i3 - 1;
                boolean d = ((eg7) messagesController.G0.get(0)).d();
                ArrayList arrayList5 = messagesController.G0;
                if (d) {
                    arrayList5.add(1, eg7Var);
                } else {
                    arrayList5.add(0, eg7Var);
                }
            } else {
                int size2 = arrayList4.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size2; i6++) {
                    i5 = Math.max(i5, ((eg7) messagesController.G0.get(i6)).f);
                }
                eg7Var.f = i5 + 1;
                messagesController.G0.add(eg7Var);
            }
            messagesController.J0.put(eg7Var.a, eg7Var);
            int i7 = eg7Var.a;
            if (i7 != 0 && hashSet.remove(Integer.valueOf(i7))) {
                messagesController.J4();
            }
            if (hashSet.contains(0)) {
                messagesController.g5(null);
            }
            if (messagesController.G0.size() == 1 && lka.m(messagesController.currentAccount) != 5) {
                lka.m1 = 5;
                a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", lka.m1).apply();
            }
            messagesController.p3();
        } else {
            eVar.getMessagesController().E3(eg7Var);
        }
        oj7 messagesStorage = eVar.getMessagesStorage();
        messagesStorage.a.c(new rv6(messagesStorage, eg7Var, z3, (byte) 5));
        if (z3) {
            TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
            ArrayList T0 = eVar.getMessagesController().T0();
            int size3 = T0.size();
            for (int i8 = 0; i8 < size3; i8 = ig4.g(((eg7) T0.get(i8)).a, i8, 1, tL_messages_updateDialogFiltersOrder.order)) {
            }
            eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void x0(TLRPC.TL_error tL_error, e eVar, b41 b41Var) {
        if (tL_error != null && !TextUtils.isEmpty(tL_error.text)) {
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                new i86(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("PEERS_LIST_EMPTY".equals(tL_error.text)) {
                ttb.x(null, 2131750605, b41Var, null);
            } else if ("USER_CHANNELS_TOO_MUCH".equals(tL_error.text)) {
                ttb.x(null, 2131750604, b41Var, null);
            } else if ("CHANNELS_TOO_MUCH".equals(tL_error.text)) {
                new i86(5, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                new i86(12, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                new i86(13, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("INVITE_SLUG_EXPIRED".equals(tL_error.text)) {
                ttb.x(null, 2131747927, b41Var, null);
            } else if ("FILTER_INCLUDE_TOO_MUCH".equals(tL_error.text)) {
                new i86(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("DIALOG_FILTERS_TOO_MUCH".equals(tL_error.text)) {
                new i86(3, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else {
                ttb.x(null, 2131743520, b41Var, null);
            }
        }
    }

    public static void z0(final eg7 eg7Var, final int i, final String str, final ArrayList arrayList, final boolean z, final int i2, final ArrayList arrayList2, final ArrayList arrayList3, LongSparseIntArray longSparseIntArray, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final e eVar, final Runnable runnable) {
        ArrayList<TLRPC.InputPeer> arrayList4;
        ArrayList arrayList5;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        pd pdVar = null;
        int i3 = 3;
        int i4 = 0;
        if (z6) {
            pd pdVar2 = new pd(3, null, eVar.getParentActivity());
            pdVar2.j0 = false;
            pdVar2.show();
            pdVar = pdVar2;
        }
        TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
        tL_messages_updateDialogFilter.id = eg7Var.a;
        tL_messages_updateDialogFilter.flags |= 1;
        TLRPC.TL_dialogFilter tL_dialogFilter = new TLRPC.TL_dialogFilter();
        tL_messages_updateDialogFilter.filter = tL_dialogFilter;
        int i5 = yg7.s5;
        tL_dialogFilter.contacts = (i & 1) != 0;
        tL_dialogFilter.non_contacts = (i & 2) != 0;
        tL_dialogFilter.groups = (i & 4) != 0;
        tL_dialogFilter.broadcasts = (i & 8) != 0;
        tL_dialogFilter.bots = (i & 16) != 0;
        tL_dialogFilter.exclude_muted = (i & 32) != 0;
        tL_dialogFilter.exclude_read = (i & 64) != 0;
        tL_dialogFilter.exclude_archived = (i & 128) != 0;
        tL_dialogFilter.id = eg7Var.a;
        tL_dialogFilter.title = new TLRPC.TL_textWithEntities();
        TLRPC.TL_dialogFilter tL_dialogFilter2 = tL_messages_updateDialogFilter.filter;
        TLRPC.TL_textWithEntities tL_textWithEntities = tL_dialogFilter2.title;
        tL_textWithEntities.text = str;
        tL_textWithEntities.entities = arrayList;
        tL_dialogFilter2.title_noanimate = z;
        int i6 = tL_dialogFilter2.flags;
        if (i2 < 0) {
            tL_dialogFilter2.flags = i6 & (-134217729);
            tL_dialogFilter2.color = 0;
        } else {
            tL_dialogFilter2.flags = i6 | 134217728;
            tL_dialogFilter2.color = i2;
        }
        yg7 messagesController = eVar.getMessagesController();
        ArrayList arrayList6 = new ArrayList();
        if (longSparseIntArray.size() != 0) {
            int size = longSparseIntArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                long keyAt = longSparseIntArray.keyAt(i7);
                if (!uh3.B(keyAt)) {
                    arrayList6.add(Long.valueOf(keyAt));
                }
            }
            Collections.sort(arrayList6, new eh4(longSparseIntArray, (byte) 0));
        }
        int i8 = 0;
        while (i8 < i3) {
            TLRPC.TL_dialogFilter tL_dialogFilter3 = tL_messages_updateDialogFilter.filter;
            if (i8 == 0) {
                arrayList4 = tL_dialogFilter3.include_peers;
                arrayList5 = arrayList2;
            } else if (i8 == 1) {
                arrayList4 = tL_dialogFilter3.exclude_peers;
                arrayList5 = arrayList3;
            } else {
                arrayList4 = tL_dialogFilter3.pinned_peers;
                arrayList5 = arrayList6;
            }
            int size2 = arrayList5.size();
            while (i4 < size2) {
                ArrayList arrayList7 = arrayList5;
                Long l = (Long) arrayList7.get(i4);
                pd pdVar3 = pdVar;
                int i9 = size2;
                long longValue = l.longValue();
                if ((i8 != 0 || longSparseIntArray.indexOfKey(longValue) < 0) && !uh3.B(longValue)) {
                    if (longValue > 0) {
                        TLRPC.User X1 = messagesController.X1(l);
                        if (X1 != null) {
                            TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                            tL_inputPeerUser.user_id = longValue;
                            tL_inputPeerUser.access_hash = X1.access_hash;
                            arrayList4.add(tL_inputPeerUser);
                        }
                    } else {
                        long j = -longValue;
                        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
                        if (M0 != null) {
                            if (ne2.T(M0)) {
                                TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
                                tL_inputPeerChannel.channel_id = j;
                                tL_inputPeerChannel.access_hash = M0.access_hash;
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
                pdVar = pdVar3;
                size2 = i9;
                arrayList5 = arrayList7;
            }
            i8++;
            i3 = 3;
            i4 = 0;
        }
        final pd pdVar4 = pdVar;
        eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                final boolean z7 = z6;
                final pd pdVar5 = pdVar4;
                final eg7 eg7Var2 = eg7Var;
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
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z13 = z7;
                        Runnable runnable3 = runnable2;
                        if (z13) {
                            pd pdVar6 = pdVar5;
                            if (pdVar6 != null) {
                                try {
                                    pdVar6.dismiss();
                                } catch (Exception e) {
                                    ue4.g(e, true);
                                }
                            }
                            gi4.v0(eg7Var2, i10, str2, arrayList8, z8, i11, arrayList9, arrayList10, z9, z10, z11, z12, eVar2, runnable3);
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
        v0(eg7Var, i, str, arrayList, z, i2, arrayList2, arrayList3, z2, z3, z4, z5, eVar, null);
    }

    public final void A0(boolean z) {
        ArrayList arrayList;
        if (z) {
            arrayList = this.G;
        } else {
            arrayList = this.H;
        }
        UsersSelectActivity usersSelectActivity = new UsersSelectActivity(this.E, arrayList, z);
        usersSelectActivity.G = this.r.c();
        usersSelectActivity.n = new r51((byte) 6, this, z);
        presentFragment(usersSelectActivity);
    }

    public final void B0(wh4 wh4Var, CharSequence charSequence, Object obj, boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        pd pdVar = alertDialog$Builder.a;
        if (z) {
            pdVar.S = of6.M0(2131750664, null);
            if (obj instanceof String) {
                pdVar.U = of6.a0(null, null, 2131750665, charSequence);
            } else if (obj instanceof TLRPC.User) {
                pdVar.U = of6.a0(null, null, 2131750663, charSequence);
            } else {
                pdVar.U = of6.a0(null, null, 2131750666, charSequence);
            }
        } else {
            pdVar.S = of6.M0(2131750669, null);
            if (obj instanceof String) {
                pdVar.U = of6.a0(null, null, 2131750670, charSequence);
            } else if (obj instanceof TLRPC.User) {
                pdVar.U = of6.a0(null, null, 2131750668, charSequence);
            } else {
                pdVar.U = of6.a0(null, null, 2131750671, charSequence);
            }
        }
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        alertDialog$Builder.j(of6.M0(2131744498, null), new ih(this, wh4Var, z, (byte) 8));
        showDialog(pdVar);
        TextView textView = (TextView) pdVar.c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, null);
        }
    }

    public final void C0() {
        String str;
        int i;
        String M0;
        int size;
        ArrayList arrayList;
        int size2;
        ArrayList arrayList2;
        int i2;
        ArrayList arrayList3 = this.P;
        arrayList3.clear();
        ArrayList arrayList4 = this.Q;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        String M02 = of6.M0(2131750690, null);
        if (n0(this.x)) {
            if (this.y) {
                i2 = 2131750692;
            } else {
                i2 = 2131750691;
            }
            str = of6.M0(i2, null);
        } else {
            str = null;
        }
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final gi4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                gi4 gi4Var = this.b;
                switch (b) {
                    case 0:
                        gi4Var.q0();
                        return;
                    case 1:
                        gi4Var.A0(true);
                        return;
                    case 2:
                        gi4Var.e = true;
                        gi4Var.C0();
                        return;
                    case 3:
                        gi4Var.A0(false);
                        return;
                    case 4:
                        gi4Var.f = true;
                        gi4Var.C0();
                        return;
                    default:
                        eg7 eg7Var = gi4Var.r;
                        if (eg7Var != null && eg7Var.c()) {
                            hq4.W0(gi4Var, eg7Var.a, new gh4(gi4Var, (byte) 0));
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gi4Var.getParentActivity());
                        String M03 = of6.M0(2131750747, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M03;
                        pdVar.U = of6.M0(2131750746, null);
                        alertDialog$Builder.g(of6.M0(2131752562, null), null);
                        alertDialog$Builder.j(of6.M0(2131751555, null), new dh4(gi4Var, (byte) 2));
                        gi4Var.showDialog(pdVar);
                        TextView textView = (TextView) pdVar.c(-1);
                        if (textView != null) {
                            uub.X(textView, wtb.q7, null);
                            return;
                        }
                        return;
                }
            }
        };
        ?? kaVar = new ka(11, false);
        kaVar.d = M02;
        kaVar.e = str;
        kaVar.c = onClickListener;
        arrayList4.add(kaVar);
        this.d = arrayList4.size();
        arrayList4.add(new ka(2, false));
        arrayList4.add(wh4.d(null));
        String M03 = of6.M0(2131750730, null);
        ?? kaVar2 = new ka(0, false);
        kaVar2.d = M03;
        arrayList4.add(kaVar2);
        wh4 b = wh4.b(2131232029, of6.M0(2131750770, null), false);
        b.c = new View.OnClickListener(this) {
            public final gi4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                gi4 gi4Var = this.b;
                switch (b2) {
                    case 0:
                        gi4Var.q0();
                        return;
                    case 1:
                        gi4Var.A0(true);
                        return;
                    case 2:
                        gi4Var.e = true;
                        gi4Var.C0();
                        return;
                    case 3:
                        gi4Var.A0(false);
                        return;
                    case 4:
                        gi4Var.f = true;
                        gi4Var.C0();
                        return;
                    default:
                        eg7 eg7Var = gi4Var.r;
                        if (eg7Var != null && eg7Var.c()) {
                            hq4.W0(gi4Var, eg7Var.a, new gh4(gi4Var, (byte) 0));
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gi4Var.getParentActivity());
                        String M032 = of6.M0(2131750747, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M032;
                        pdVar.U = of6.M0(2131750746, null);
                        alertDialog$Builder.g(of6.M0(2131752562, null), null);
                        alertDialog$Builder.j(of6.M0(2131751555, null), new dh4(gi4Var, (byte) 2));
                        gi4Var.showDialog(pdVar);
                        TextView textView = (TextView) pdVar.c(-1);
                        if (textView != null) {
                            uub.X(textView, wtb.q7, null);
                            return;
                        }
                        return;
                }
            }
        };
        arrayList4.add(b);
        int i3 = this.E;
        int i4 = yg7.s5;
        if ((i3 & 1) != 0) {
            arrayList4.add(wh4.c(1, of6.M0(2131750748, null), "contacts", true));
        }
        if ((this.E & 2) != 0) {
            arrayList4.add(wh4.c(2, of6.M0(2131750675, null), "non_contacts", true));
        }
        if ((this.E & 4) != 0) {
            arrayList4.add(wh4.c(4, of6.M0(2131750731, null), "groups", true));
        }
        if ((this.E & 8) != 0) {
            arrayList4.add(wh4.c(8, of6.M0(2131750757, null), "channels", true));
        }
        if ((this.E & 16) != 0) {
            arrayList4.add(wh4.c(16, of6.M0(2131750758, null), "bots", true));
        }
        int i5 = 5;
        if (!this.G.isEmpty()) {
            if (!this.e && this.G.size() >= 8) {
                size2 = Math.min(5, this.G.size());
            } else {
                size2 = this.G.size();
            }
            int i6 = 0;
            while (true) {
                arrayList2 = this.G;
                if (i6 >= size2) {
                    break;
                }
                int i7 = i5;
                long longValue = ((Long) arrayList2.get(i6)).longValue();
                ?? kaVar3 = new ka(1, false);
                kaVar3.g = true;
                kaVar3.h = longValue;
                arrayList4.add(kaVar3);
                i6++;
                i5 = i7;
            }
            i = i5;
            if (size2 != arrayList2.size()) {
                wh4 b2 = wh4.b(2131230874, of6.G(this.G.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                b2.c = new View.OnClickListener(this) {
                    public final gi4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b22 = r2;
                        gi4 gi4Var = this.b;
                        switch (b22) {
                            case 0:
                                gi4Var.q0();
                                return;
                            case 1:
                                gi4Var.A0(true);
                                return;
                            case 2:
                                gi4Var.e = true;
                                gi4Var.C0();
                                return;
                            case 3:
                                gi4Var.A0(false);
                                return;
                            case 4:
                                gi4Var.f = true;
                                gi4Var.C0();
                                return;
                            default:
                                eg7 eg7Var = gi4Var.r;
                                if (eg7Var != null && eg7Var.c()) {
                                    hq4.W0(gi4Var, eg7Var.a, new gh4(gi4Var, (byte) 0));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gi4Var.getParentActivity());
                                String M032 = of6.M0(2131750747, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M032;
                                pdVar.U = of6.M0(2131750746, null);
                                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                alertDialog$Builder.j(of6.M0(2131751555, null), new dh4(gi4Var, (byte) 2));
                                gi4Var.showDialog(pdVar);
                                TextView textView = (TextView) pdVar.c(-1);
                                if (textView != null) {
                                    uub.X(textView, wtb.q7, null);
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
        arrayList4.add(wh4.d(of6.M0(2131750729, null)));
        eg7 eg7Var = this.r;
        if (!eg7Var.c()) {
            String M04 = of6.M0(2131750735, null);
            ?? kaVar4 = new ka(0, false);
            kaVar4.d = M04;
            arrayList4.add(kaVar4);
            wh4 b3 = wh4.b(2131232029, of6.M0(2131750672, null), false);
            b3.c = new View.OnClickListener(this) {
                public final gi4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b22 = r2;
                    gi4 gi4Var = this.b;
                    switch (b22) {
                        case 0:
                            gi4Var.q0();
                            return;
                        case 1:
                            gi4Var.A0(true);
                            return;
                        case 2:
                            gi4Var.e = true;
                            gi4Var.C0();
                            return;
                        case 3:
                            gi4Var.A0(false);
                            return;
                        case 4:
                            gi4Var.f = true;
                            gi4Var.C0();
                            return;
                        default:
                            eg7 eg7Var2 = gi4Var.r;
                            if (eg7Var2 != null && eg7Var2.c()) {
                                hq4.W0(gi4Var, eg7Var2.a, new gh4(gi4Var, (byte) 0));
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gi4Var.getParentActivity());
                            String M032 = of6.M0(2131750747, null);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = M032;
                            pdVar.U = of6.M0(2131750746, null);
                            alertDialog$Builder.g(of6.M0(2131752562, null), null);
                            alertDialog$Builder.j(of6.M0(2131751555, null), new dh4(gi4Var, (byte) 2));
                            gi4Var.showDialog(pdVar);
                            TextView textView = (TextView) pdVar.c(-1);
                            if (textView != null) {
                                uub.X(textView, wtb.q7, null);
                                return;
                            }
                            return;
                    }
                }
            };
            arrayList4.add(b3);
            int i8 = this.E;
            int i9 = yg7.s5;
            if ((i8 & 32) != 0) {
                arrayList4.add(wh4.c(32, of6.M0(2131750693, null), "muted", false));
            }
            if ((this.E & 64) != 0) {
                arrayList4.add(wh4.c(64, of6.M0(2131750674, null), "read", false));
            }
            if ((this.E & 128) != 0) {
                arrayList4.add(wh4.c(128, of6.M0(2131750761, null), "archived", false));
            }
            if (!this.H.isEmpty()) {
                if (!this.f && this.H.size() >= 8) {
                    size = Math.min(i, this.H.size());
                } else {
                    size = this.H.size();
                }
                int i10 = 0;
                while (true) {
                    arrayList = this.H;
                    if (i10 >= size) {
                        break;
                    }
                    long longValue2 = ((Long) arrayList.get(i10)).longValue();
                    ?? kaVar5 = new ka(1, false);
                    kaVar5.g = false;
                    kaVar5.h = longValue2;
                    arrayList4.add(kaVar5);
                    i10++;
                }
                if (size != arrayList.size()) {
                    wh4 b4 = wh4.b(2131230874, of6.G(this.H.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                    b4.c = new View.OnClickListener(this) {
                        public final gi4 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b22 = r2;
                            gi4 gi4Var = this.b;
                            switch (b22) {
                                case 0:
                                    gi4Var.q0();
                                    return;
                                case 1:
                                    gi4Var.A0(true);
                                    return;
                                case 2:
                                    gi4Var.e = true;
                                    gi4Var.C0();
                                    return;
                                case 3:
                                    gi4Var.A0(false);
                                    return;
                                case 4:
                                    gi4Var.f = true;
                                    gi4Var.C0();
                                    return;
                                default:
                                    eg7 eg7Var2 = gi4Var.r;
                                    if (eg7Var2 != null && eg7Var2.c()) {
                                        hq4.W0(gi4Var, eg7Var2.a, new gh4(gi4Var, (byte) 0));
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gi4Var.getParentActivity());
                                    String M032 = of6.M0(2131750747, null);
                                    pd pdVar = alertDialog$Builder.a;
                                    pdVar.S = M032;
                                    pdVar.U = of6.M0(2131750746, null);
                                    alertDialog$Builder.g(of6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(of6.M0(2131751555, null), new dh4(gi4Var, (byte) 2));
                                    gi4Var.showDialog(pdVar);
                                    TextView textView = (TextView) pdVar.c(-1);
                                    if (textView != null) {
                                        uub.X(textView, wtb.q7, null);
                                        return;
                                    }
                                    return;
                            }
                        }
                    };
                    arrayList4.add(b4);
                }
            }
            arrayList4.add(wh4.d(of6.M0(2131750734, null)));
        }
        if (getMessagesController().m4 || !getUserConfig().p()) {
            arrayList4.add(new ka(9, false));
            arrayList4.add(new ka(10, false));
            arrayList4.add(wh4.d(of6.M0(2131750573, null)));
        }
        ArrayList arrayList5 = this.M;
        if (arrayList5.isEmpty()) {
            String M05 = of6.M0(2131750660, null);
            ?? kaVar6 = new ka(0, false);
            kaVar6.d = M05;
            kaVar6.f = true;
            arrayList4.add(kaVar6);
            arrayList4.add(wh4.b(2131232038, of6.M0(2131750659, null), false));
            arrayList4.add(wh4.d(of6.M0(2131750700, null)));
        } else {
            String M06 = of6.M0(2131750702, null);
            ?? kaVar7 = new ka(0, false);
            kaVar7.d = M06;
            kaVar7.f = true;
            arrayList4.add(kaVar7);
            arrayList4.add(new ka(8, false));
            for (int i11 = 0; i11 < arrayList5.size(); i11++) {
                ?? kaVar8 = new ka(7, false);
                kaVar8.m = (TL_chatlists.TL_exportedChatlistInvite) arrayList5.get(i11);
                arrayList4.add(kaVar8);
            }
            if (eg7Var.c()) {
                M0 = of6.M0(2131750700, null);
            } else {
                M0 = of6.M0(2131750701, null);
            }
            arrayList4.add(wh4.d(M0));
        }
        if (!this.s) {
            wh4 b5 = wh4.b(0, of6.M0(2131750747, null), true);
            b5.c = new View.OnClickListener(this) {
                public final gi4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b22 = r2;
                    gi4 gi4Var = this.b;
                    switch (b22) {
                        case 0:
                            gi4Var.q0();
                            return;
                        case 1:
                            gi4Var.A0(true);
                            return;
                        case 2:
                            gi4Var.e = true;
                            gi4Var.C0();
                            return;
                        case 3:
                            gi4Var.A0(false);
                            return;
                        case 4:
                            gi4Var.f = true;
                            gi4Var.C0();
                            return;
                        default:
                            eg7 eg7Var2 = gi4Var.r;
                            if (eg7Var2 != null && eg7Var2.c()) {
                                hq4.W0(gi4Var, eg7Var2.a, new gh4(gi4Var, (byte) 0));
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gi4Var.getParentActivity());
                            String M032 = of6.M0(2131750747, null);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = M032;
                            pdVar.U = of6.M0(2131750746, null);
                            alertDialog$Builder.g(of6.M0(2131752562, null), null);
                            alertDialog$Builder.j(of6.M0(2131751555, null), new dh4(gi4Var, (byte) 2));
                            gi4Var.showDialog(pdVar);
                            TextView textView = (TextView) pdVar.c(-1);
                            if (textView != null) {
                                uub.X(textView, wtb.q7, null);
                                return;
                            }
                            return;
                    }
                }
            };
            arrayList4.add(b5);
            arrayList4.add(wh4.d(null));
        }
        di4 di4Var = this.b;
        if (di4Var != null) {
            di4Var.E(arrayList3, arrayList4);
        }
    }

    public final void D0() {
        int attachedScrapChildCount;
        View P;
        try {
            if (this.a != null) {
                int w0 = wtb.w0(null, wtb.y6, false);
                int w02 = wtb.w0(null, wtb.Zl, false);
                if (w0 != this.W || w02 != this.X) {
                    this.W = w0;
                    this.X = w02;
                    for (int i = 0; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.a.getChildCount();
                        } else {
                            ru ruVar = this.a;
                            if (i == 1) {
                                attachedScrapChildCount = ruVar.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = ruVar.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = ruVar.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                P = this.a.getChildAt(i2);
                            } else {
                                ru ruVar2 = this.a;
                                if (i == 1) {
                                    P = ruVar2.X(i2);
                                } else if (i == 2) {
                                    P = ruVar2.Q(i2);
                                } else {
                                    P = ruVar2.P(i2);
                                }
                            }
                            if (P instanceof ugc) {
                                ugc ugcVar = (ugc) P;
                                ugcVar.b0 = true;
                                ugcVar.R = w0;
                                ugcVar.S = w02;
                                if (i != 0) {
                                    ((ugc) P).i(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.m6));
        hashSet.add(Integer.valueOf(wtb.li));
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    @Override
    public final boolean canBeginSlide() {
        return k0(true);
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        boolean z = this.s;
        ara araVar = this.simpleActionBar;
        eg7 eg7Var = this.r;
        if (z) {
            araVar.setTitle(of6.M0(2131750685, null));
        } else {
            Paint.FontMetricsInt titleFontMetricsInt = araVar.getTitleFontMetricsInt();
            this.simpleActionBar.setTitle(s87.B5(sx3.m(eg7Var.b, titleFontMetricsInt, false, null, 0), eg7Var.c, titleFontMetricsInt, false));
            ara araVar2 = this.simpleActionBar;
            if (araVar2 != null) {
                int i3 = 26;
                if (araVar2.getTitleTextView() != null) {
                    tra titleTextView = this.simpleActionBar.getTitleTextView();
                    if (this.y) {
                        i = 0;
                    } else {
                        i = 26;
                    }
                    titleTextView.setEmojiCacheType(i);
                }
                if (this.simpleActionBar.getTitleTextView2() != null) {
                    tra titleTextView2 = this.simpleActionBar.getTitleTextView2();
                    if (this.y) {
                        i3 = 0;
                    }
                    titleTextView2.setEmojiCacheType(i3);
                }
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ep2(this, (byte) 16));
        ara araVar3 = this.simpleActionBar;
        if (this.s) {
            i2 = 2131751710;
        } else {
            i2 = 2131745661;
        }
        this.c = araVar3.B(1, of6.M0(i2, null), null, null);
        w91 w91Var = new w91((byte) 2, context, this);
        this.fragmentView = w91Var;
        ru ruVar = new ru((byte) 17, context, this);
        this.a = ruVar;
        ruVar.y1();
        this.a.setLayoutManager(new u86(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        w91Var.addView(this.a, sye.c(-1.0f, -1));
        ru ruVar2 = this.a;
        di4 di4Var = new di4(this, context);
        this.b = di4Var;
        ruVar2.setAdapter(di4Var);
        this.a.setOnItemClickListener(new u(this, (byte) 27));
        this.a.setOnItemLongClickListener(new dh4(this, (byte) 1));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.a.setItemAnimator(yd3Var);
        this.a.setOnScrollListener(new gq2(this, (byte) 11));
        l0(false);
        if (!this.O && eg7Var != null && eg7Var.c()) {
            this.O = true;
            TL_chatlists.TL_chatlists_getExportedInvites tL_chatlists_getExportedInvites = new TL_chatlists.TL_chatlists_getExportedInvites();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tL_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = eg7Var.a;
            this.N = getConnectionsManager().sendRequest(tL_chatlists_getExportedInvites, new ih4(this, (byte) 0));
        }
        return this.fragmentView;
    }

    @Override
    public final lc9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        sb2 sb2Var = new sb2(this, (byte) 4);
        arrayList.add(new wub(this.a, 16, new Class[]{fj5.class, pqb.class, ugc.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        arrayList.add(new wub(this.a, 262144, new Class[]{pqb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.p7));
        arrayList.add(new wub(this.a, 262144, new Class[]{pqb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.q6));
        arrayList.add(new wub(this.a, 262144, new Class[]{pqb.class}, new String[]{"ImageView"}, (Drawable[]) null, (vub) null, wtb.N6));
        arrayList.add(new wub(this.a, 0, new Class[]{ugc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, sb2Var, wtb.n6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean k0(boolean z) {
        if (this.c.x.f) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                boolean z2 = this.s;
                pd pdVar = alertDialog$Builder.a;
                if (z2) {
                    pdVar.S = of6.M0(2131750740, null);
                    pdVar.U = of6.M0(2131750742, null);
                    alertDialog$Builder.j(of6.M0(2131750741, null), new dh4(this, (byte) 0));
                } else {
                    pdVar.S = of6.M0(2131750739, null);
                    pdVar.U = of6.M0(2131750743, null);
                    alertDialog$Builder.j(of6.M0(2131754201, null), new dh4(this, (byte) 3));
                }
                alertDialog$Builder.g(of6.M0(2131747294, null), new dh4(this, (byte) 4));
                showDialog(pdVar);
            }
            return false;
        }
        return true;
    }

    public final void l0(boolean z) {
        boolean z2;
        boolean z3 = true;
        if (!TextUtils.isEmpty(this.x) && this.x.length() <= 12) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if ((this.E & yg7.t5) == 0 && this.G.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2 && !this.s) {
                this.h = false;
                eg7 eg7Var = this.r;
                if (eg7Var.h.size() != this.G.size()) {
                    this.h = true;
                }
                if (eg7Var.i.size() != this.H.size()) {
                    this.h = true;
                }
                if (eg7Var.m != this.F) {
                    this.h = true;
                }
                if (!this.h) {
                    Collections.sort(eg7Var.h);
                    Collections.sort(this.G);
                    if (!eg7Var.h.equals(this.G)) {
                        this.h = true;
                    }
                    Collections.sort(eg7Var.i);
                    Collections.sort(this.H);
                    if (!eg7Var.i.equals(this.H)) {
                        this.h = true;
                    }
                }
                if (eg7Var.n == (!this.y) && TextUtils.equals(eg7Var.b, this.x) && eg7Var.g == this.E) {
                    z3 = this.h;
                }
                z2 = z3;
            }
        }
        this.c.a(z2, z);
    }

    public final void m0() {
        String M0;
        if (this.s) {
            if (TextUtils.isEmpty(this.x) || !this.n) {
                int i = this.E;
                int i2 = yg7.t5;
                int i3 = i & i2;
                String str = "";
                if ((i3 & i2) == i2) {
                    if ((i & 64) != 0) {
                        M0 = of6.M0(2131750687, null);
                    } else {
                        if ((i & 32) != 0) {
                            M0 = of6.M0(2131750688, null);
                        }
                        M0 = "";
                    }
                } else if ((i3 & 1) != 0) {
                    if ((i3 & (-2)) == 0) {
                        M0 = of6.M0(2131750748, null);
                    }
                    M0 = "";
                } else if ((i3 & 2) != 0) {
                    if ((i3 & (-3)) == 0) {
                        M0 = of6.M0(2131750675, null);
                    }
                    M0 = "";
                } else if ((i3 & 4) != 0) {
                    if ((i3 & (-5)) == 0) {
                        M0 = of6.M0(2131750731, null);
                    }
                    M0 = "";
                } else if ((i3 & 16) != 0) {
                    if ((i3 & (-17)) == 0) {
                        M0 = of6.M0(2131750758, null);
                    }
                    M0 = "";
                } else {
                    if ((i3 & 8) != 0 && (i3 & (-9)) == 0) {
                        M0 = of6.M0(2131750757, null);
                    }
                    M0 = "";
                }
                if (M0.length() <= 12) {
                    str = M0;
                }
                this.x = str;
                uh4 uh4Var = this.J;
                if (uh4Var != null) {
                    uh4Var.e(om.cloneSpans(str, -1, uh4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                }
                od9 L = this.a.L(this.d);
                if (L != null) {
                    this.b.y(L);
                }
            }
        }
    }

    public final void o0() {
        yt2 yt2Var;
        yg7 messagesController = getMessagesController();
        eg7 eg7Var = this.r;
        messagesController.x5(eg7Var);
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        for (int i = 0; i < eg7Var.h.size(); i++) {
            long longValue = ((Long) eg7Var.h.get(i)).longValue();
            if (longValue < 0 && j0(getMessagesController().M0(Long.valueOf(-longValue)))) {
                arrayList.add(getMessagesController().j1(longValue));
            }
        }
        if (getUserConfig().p()) {
            yt2Var = getMessagesController().l4.m1;
        } else {
            yt2Var = getMessagesController().l4.l1;
        }
        if (arrayList.size() > yt2Var.f()) {
            showDialog(new i86(4, this.currentAccount, null, getParentActivity(), this));
        } else if (!arrayList.isEmpty()) {
            TL_chatlists.TL_chatlists_exportChatlistInvite tL_chatlists_exportChatlistInvite = new TL_chatlists.TL_chatlists_exportChatlistInvite();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tL_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = eg7Var.a;
            tL_chatlists_exportChatlistInvite.peers = arrayList;
            tL_chatlists_exportChatlistInvite.title = "";
            getConnectionsManager().sendRequest(tL_chatlists_exportChatlistInvite, new ih4(this, (byte) 1));
        } else {
            ch4 ch4Var = new ch4(eg7Var, null);
            ch4Var.y = new gh4(this, (byte) 3);
            ch4Var.x = new gh4(this, (byte) 4);
            presentFragment(ch4Var);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        nv3 nv3Var;
        bi4 bi4Var = this.L;
        if (bi4Var != null && (nv3Var = bi4Var.b) != null && nv3Var.e) {
            if (z) {
                nv3Var.m(true);
                return false;
            }
            return false;
        }
        return k0(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        C0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.N != 0) {
            getConnectionsManager().cancelRequest(this.N, true);
        }
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        bi4 bi4Var;
        View view = this.fragmentView;
        if (view != null && (bi4Var = this.L) != null && bi4Var.b.e) {
            view.requestLayout();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        C0();
        u84 u84Var = this.U;
        if (u84Var != null) {
            u84Var.run();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        nv3 nv3Var;
        int themedColor;
        try {
            super.onThemeColorsChanged();
            D0();
            try {
                bi4 bi4Var = this.L;
                if (bi4Var != null && (nv3Var = bi4Var.b) != null && nv3Var.getEditText() != null && (themedColor = getThemedColor(wtb.Fi)) != this.V) {
                    this.V = themedColor;
                    this.L.b.getEditText().setEmojiColor(Integer.valueOf(themedColor));
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        } catch (Exception e2) {
            ue4.g(e2, true);
        }
    }

    public final void p0() {
        if (this.w) {
            this.w = false;
            Paint.FontMetricsInt titleFontMetricsInt = this.simpleActionBar.getTitleFontMetricsInt();
            eg7 eg7Var = this.r;
            Spannable B5 = s87.B5(sx3.m(eg7Var.b, titleFontMetricsInt, false, null, 0), eg7Var.c, titleFontMetricsInt, false);
            ara araVar = this.simpleActionBar;
            araVar.getClass();
            j63 j63Var = j63.h;
            if (!araVar.O()) {
                araVar.setTitle(B5);
                return;
            } else {
                araVar.c.e(B5, true, 220L, j63Var);
                return;
            }
        }
        finishFragment();
    }

    public final void q0() {
        int i;
        int i2;
        this.y = !this.y;
        vh4 vh4Var = this.K;
        if (vh4Var != null) {
            zi ziVar = vh4Var.r;
            String str = null;
            if (n0(this.x)) {
                if (this.y) {
                    i2 = 2131750692;
                } else {
                    i2 = 2131750691;
                }
                str = of6.M0(i2, null);
            }
            ziVar.setText(str);
        }
        dm.r(this.currentAccount, this.y);
        l0(true);
        ara araVar = this.simpleActionBar;
        if (araVar != null) {
            int i3 = 26;
            if (araVar.getTitleTextView() != null) {
                tra titleTextView = this.simpleActionBar.getTitleTextView();
                if (this.y) {
                    i = 0;
                } else {
                    i = 26;
                }
                titleTextView.setEmojiCacheType(i);
            }
            if (this.simpleActionBar.getTitleTextView2() != null) {
                tra titleTextView2 = this.simpleActionBar.getTitleTextView2();
                if (this.y) {
                    i3 = 0;
                }
                titleTextView2.setEmojiCacheType(i3);
            }
        }
    }

    public final void r0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite != null) {
            int i = 0;
            while (true) {
                arrayList = this.M;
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
                    eg7 eg7Var = this.r;
                    int i2 = eg7Var.g;
                    int i3 = yg7.s5;
                    eg7Var.g = i2 & (-513);
                }
                C0();
            }
        }
    }

    public final void s0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
        ArrayList arrayList;
        if (tL_exportedChatlistInvite == null) {
            return;
        }
        int i = 0;
        while (true) {
            arrayList = this.M;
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
        C0();
    }

    public final void t0(int i, boolean z) {
        eg7 eg7Var;
        if (!this.T && (eg7Var = this.r) != null && eg7Var.c() && eg7Var.e()) {
            this.T = true;
            this.U = new u84(this, z, i, (byte) 1);
            if (getLayoutContainer() != null) {
                this.U.run();
                this.U = null;
            }
        }
    }

    public final void u0(ArrayList arrayList, ArrayList arrayList2, boolean z) {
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
                t0(size, true);
            } else if (i > 0) {
                t0(i, false);
            }
        } else if (size > 0) {
            t0(size, false);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0() {
        ek5 ek5Var = this.S;
        if (ek5Var != null) {
            ek5Var.f(true);
            this.S = null;
        }
        y0(new hh4(this, (byte) 0), true);
    }

    public final void y0(Runnable runnable, boolean z) {
        CharSequence[] charSequenceArr = {this.x};
        z0(this.r, this.E, charSequenceArr[0].toString(), getMediaDataController().Y(charSequenceArr, false, true), true ^ this.y, this.F, this.G, this.H, this.I, this.s, false, this.h, true, z, this, new c24(this, runnable, (byte) 26));
    }
}
