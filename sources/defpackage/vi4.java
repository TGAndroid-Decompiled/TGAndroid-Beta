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
public final class vi4 extends e {
    public int E;
    public int F;
    public ArrayList G;
    public ArrayList H;
    public final LongSparseIntArray I;
    public ki4 J;
    public li4 K;
    public qi4 L;
    public final ArrayList M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final ArrayList Q;
    public float R;
    public uk5 S;
    public boolean T;
    public y84 U;
    public int V;
    public int W;
    public int X;
    public xu a;
    public si4 b;
    public dta c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final wg7 r;
    public boolean s;
    public boolean w;
    public CharSequence x;
    public boolean y;

    public vi4(wg7 wg7Var, ArrayList arrayList) {
        super(null);
        wg7 wg7Var2;
        this.d = -1;
        this.y = true;
        this.M = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = -5.0f;
        this.r = wg7Var;
        if (wg7Var == null) {
            wg7 wg7Var3 = new wg7();
            this.r = wg7Var3;
            wg7Var3.a = 2;
            while (true) {
                Object obj = getMessagesController().L0.get(this.r.a);
                wg7Var2 = this.r;
                if (obj == null) {
                    break;
                }
                wg7Var2.a++;
            }
            wg7Var2.b = "";
            wg7Var2.m = (int) (Math.random() * 8.0d);
            this.s = true;
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(ul.M(17.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r.b);
        this.x = spannableStringBuilder;
        CharSequence m = yx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.x = m;
        this.x = k97.C5(m, this.r.c, textPaint.getFontMetricsInt(), false);
        boolean z = !this.r.n;
        this.y = z;
        jm.r(this.currentAccount, z);
        wg7 wg7Var4 = this.r;
        this.E = wg7Var4.g;
        this.F = wg7Var4.m;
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
            SharedPreferences e1 = qh7.e1();
            if (!e1.getBoolean("n_" + i, false) && (context = a.b) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.append((CharSequence) "  ");
                SpannableString spannableString = new SpannableString("NEW");
                if (z) {
                    Drawable e = f10.e(context, 2131232277);
                    e.setBounds(0, -ul.M(8.0f), e.getIntrinsicWidth(), e.getIntrinsicHeight() - ul.M(8.0f));
                    spannableString.setSpan(new ImageSpan(e, 0), 0, spannableString.length(), 33);
                } else {
                    Drawable e2 = f10.e(context, 2131232275);
                    Drawable e3 = f10.e(context, 2131232276);
                    int x0 = svb.x0(null, svb.Ii, false);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    e2.setColorFilter(new PorterDuffColorFilter(x0, mode));
                    e3.setColorFilter(new PorterDuffColorFilter(svb.x0(null, svb.Hi, false), mode));
                    uo2 uo2Var = new uo2(e2, e3);
                    uo2Var.setBounds(0, 0, uo2Var.getIntrinsicWidth(), uo2Var.getIntrinsicHeight());
                    spannableString.setSpan(new ImageSpan(uo2Var, 0), 0, spannableString.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
                return spannableStringBuilder;
            }
        }
        return str;
    }

    public static boolean j0(TLRPC.Chat chat) {
        if (!se2.y(3, chat)) {
            if (!se2.t0(chat) || chat.join_request) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean n0(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            um[] umVarArr = (um[]) spanned.getSpans(0, spanned.length(), um.class);
            if (umVarArr != null && umVarArr.length > 0) {
                return true;
            }
        }
        return false;
    }

    public static void v0(wg7 wg7Var, int i, String str, ArrayList arrayList, boolean z, int i2, ArrayList arrayList2, ArrayList arrayList3, boolean z2, boolean z3, boolean z4, boolean z5, e eVar, Runnable runnable) {
        if (wg7Var.g != i || z4) {
            wg7Var.e = -1;
            if (z5) {
                wg7Var.d = -1;
            }
        }
        wg7Var.g = i;
        wg7Var.b = str;
        wg7Var.c = arrayList;
        wg7Var.m = i2;
        wg7Var.i = arrayList3;
        wg7Var.h = arrayList2;
        wg7Var.n = z;
        if (z2) {
            qh7 messagesController = eVar.getMessagesController();
            HashSet hashSet = messagesController.q4;
            ArrayList arrayList4 = messagesController.I0;
            if (z3) {
                int size = arrayList4.size();
                int i3 = 254;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 = Math.min(i3, ((wg7) messagesController.I0.get(i4)).f);
                }
                wg7Var.f = i3 - 1;
                boolean d = ((wg7) messagesController.I0.get(0)).d();
                ArrayList arrayList5 = messagesController.I0;
                if (d) {
                    arrayList5.add(1, wg7Var);
                } else {
                    arrayList5.add(0, wg7Var);
                }
            } else {
                int size2 = arrayList4.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size2; i6++) {
                    i5 = Math.max(i5, ((wg7) messagesController.I0.get(i6)).f);
                }
                wg7Var.f = i5 + 1;
                messagesController.I0.add(wg7Var);
            }
            messagesController.L0.put(wg7Var.a, wg7Var);
            int i7 = wg7Var.a;
            if (i7 != 0 && hashSet.remove(Integer.valueOf(i7))) {
                messagesController.L4();
            }
            if (hashSet.contains(0)) {
                messagesController.i5(null);
            }
            if (messagesController.I0.size() == 1 && fma.m(messagesController.currentAccount) != 5) {
                fma.m1 = 5;
                a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", fma.m1).apply();
            }
            messagesController.q3();
        } else {
            eVar.getMessagesController().G3(wg7Var);
        }
        gk7 messagesStorage = eVar.getMessagesStorage();
        messagesStorage.a.b(new jw6(messagesStorage, wg7Var, z3, (byte) 6));
        if (z3) {
            TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
            ArrayList T0 = eVar.getMessagesController().T0();
            int size3 = T0.size();
            for (int i8 = 0; i8 < size3; i8 = xg4.g(((wg7) T0.get(i8)).a, i8, 1, tL_messages_updateDialogFiltersOrder.order)) {
            }
            eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void x0(TLRPC.TL_error tL_error, e eVar, h41 h41Var) {
        if (tL_error != null && !TextUtils.isEmpty(tL_error.text)) {
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                new z86(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("PEERS_LIST_EMPTY".equals(tL_error.text)) {
                pvb.x(null, 2131750606, h41Var, null);
            } else if ("USER_CHANNELS_TOO_MUCH".equals(tL_error.text)) {
                pvb.x(null, 2131750605, h41Var, null);
            } else if ("CHANNELS_TOO_MUCH".equals(tL_error.text)) {
                new z86(5, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                new z86(12, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                new z86(13, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("INVITE_SLUG_EXPIRED".equals(tL_error.text)) {
                pvb.x(null, 2131747888, h41Var, null);
            } else if ("FILTER_INCLUDE_TOO_MUCH".equals(tL_error.text)) {
                new z86(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("DIALOG_FILTERS_TOO_MUCH".equals(tL_error.text)) {
                new z86(3, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else {
                pvb.x(null, 2131743476, h41Var, null);
            }
        }
    }

    public static void z0(final wg7 wg7Var, final int i, final String str, final ArrayList arrayList, final boolean z, final int i2, final ArrayList arrayList2, final ArrayList arrayList3, LongSparseIntArray longSparseIntArray, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final e eVar, final Runnable runnable) {
        ArrayList<TLRPC.InputPeer> arrayList4;
        ArrayList arrayList5;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        wd wdVar = null;
        int i3 = 3;
        int i4 = 0;
        if (z6) {
            wd wdVar2 = new wd(3, null, eVar.getParentActivity());
            wdVar2.j0 = false;
            wdVar2.show();
            wdVar = wdVar2;
        }
        TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
        tL_messages_updateDialogFilter.id = wg7Var.a;
        tL_messages_updateDialogFilter.flags |= 1;
        TLRPC.TL_dialogFilter tL_dialogFilter = new TLRPC.TL_dialogFilter();
        tL_messages_updateDialogFilter.filter = tL_dialogFilter;
        int i5 = qh7.w5;
        tL_dialogFilter.contacts = (i & 1) != 0;
        tL_dialogFilter.non_contacts = (i & 2) != 0;
        tL_dialogFilter.groups = (i & 4) != 0;
        tL_dialogFilter.broadcasts = (i & 8) != 0;
        tL_dialogFilter.bots = (i & 16) != 0;
        tL_dialogFilter.exclude_muted = (i & 32) != 0;
        tL_dialogFilter.exclude_read = (i & 64) != 0;
        tL_dialogFilter.exclude_archived = (i & 128) != 0;
        tL_dialogFilter.id = wg7Var.a;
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
        qh7 messagesController = eVar.getMessagesController();
        ArrayList arrayList6 = new ArrayList();
        if (longSparseIntArray.size() != 0) {
            int size = longSparseIntArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                long keyAt = longSparseIntArray.keyAt(i7);
                if (!ai3.B(keyAt)) {
                    arrayList6.add(Long.valueOf(keyAt));
                }
            }
            Collections.sort(arrayList6, new th4(longSparseIntArray, (byte) 0));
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
                wd wdVar3 = wdVar;
                int i9 = size2;
                long longValue = l.longValue();
                if ((i8 != 0 || longSparseIntArray.indexOfKey(longValue) < 0) && !ai3.B(longValue)) {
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
                            if (se2.T(M0)) {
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
                wdVar = wdVar3;
                size2 = i9;
                arrayList5 = arrayList7;
            }
            i8++;
            i3 = 3;
            i4 = 0;
        }
        final wd wdVar4 = wdVar;
        eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                final boolean z7 = z6;
                final wd wdVar5 = wdVar4;
                final wg7 wg7Var2 = wg7Var;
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
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z13 = z7;
                        Runnable runnable3 = runnable2;
                        if (z13) {
                            wd wdVar6 = wdVar5;
                            if (wdVar6 != null) {
                                try {
                                    wdVar6.dismiss();
                                } catch (Exception e) {
                                    if4.g(e, true);
                                }
                            }
                            vi4.v0(wg7Var2, i10, str2, arrayList8, z8, i11, arrayList9, arrayList10, z9, z10, z11, z12, eVar2, runnable3);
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
        v0(wg7Var, i, str, arrayList, z, i2, arrayList2, arrayList3, z2, z3, z4, z5, eVar, null);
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
        usersSelectActivity.n = new x51((byte) 6, this, z);
        presentFragment(usersSelectActivity);
    }

    public final void B0(mi4 mi4Var, CharSequence charSequence, Object obj, boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        wd wdVar = alertDialog$Builder.a;
        if (z) {
            wdVar.S = fg6.M0(2131750665, null);
            if (obj instanceof String) {
                wdVar.U = fg6.a0(null, null, 2131750666, charSequence);
            } else if (obj instanceof TLRPC.User) {
                wdVar.U = fg6.a0(null, null, 2131750664, charSequence);
            } else {
                wdVar.U = fg6.a0(null, null, 2131750667, charSequence);
            }
        } else {
            wdVar.S = fg6.M0(2131750670, null);
            if (obj instanceof String) {
                wdVar.U = fg6.a0(null, null, 2131750671, charSequence);
            } else if (obj instanceof TLRPC.User) {
                wdVar.U = fg6.a0(null, null, 2131750669, charSequence);
            } else {
                wdVar.U = fg6.a0(null, null, 2131750672, charSequence);
            }
        }
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        alertDialog$Builder.j(fg6.M0(2131744454, null), new ph(this, mi4Var, z, (byte) 8));
        showDialog(wdVar);
        TextView textView = (TextView) wdVar.f(-1);
        if (textView != null) {
            qwb.X(textView, svb.q7, null);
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
        String M02 = fg6.M0(2131750691, null);
        if (n0(this.x)) {
            if (this.y) {
                i2 = 2131750693;
            } else {
                i2 = 2131750692;
            }
            str = fg6.M0(i2, null);
        } else {
            str = null;
        }
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final vi4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vi4 vi4Var = this.b;
                switch (b) {
                    case 0:
                        vi4Var.q0();
                        return;
                    case 1:
                        vi4Var.A0(true);
                        return;
                    case 2:
                        vi4Var.e = true;
                        vi4Var.C0();
                        return;
                    case 3:
                        vi4Var.A0(false);
                        return;
                    case 4:
                        vi4Var.f = true;
                        vi4Var.C0();
                        return;
                    default:
                        wg7 wg7Var = vi4Var.r;
                        if (wg7Var != null && wg7Var.c()) {
                            tq4.W0(vi4Var, wg7Var.a, new vh4(vi4Var, (byte) 0));
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vi4Var.getParentActivity());
                        String M03 = fg6.M0(2131750748, null);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.S = M03;
                        wdVar.U = fg6.M0(2131750747, null);
                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                        alertDialog$Builder.j(fg6.M0(2131751556, null), new sh4(vi4Var, (byte) 2));
                        vi4Var.showDialog(wdVar);
                        TextView textView = (TextView) wdVar.f(-1);
                        if (textView != null) {
                            qwb.X(textView, svb.q7, null);
                            return;
                        }
                        return;
                }
            }
        };
        ?? maVar = new ma(11, false);
        maVar.d = M02;
        maVar.e = str;
        maVar.c = onClickListener;
        arrayList4.add(maVar);
        this.d = arrayList4.size();
        arrayList4.add(new ma(2, false));
        arrayList4.add(mi4.d(null));
        String M03 = fg6.M0(2131750731, null);
        ?? maVar2 = new ma(0, false);
        maVar2.d = M03;
        arrayList4.add(maVar2);
        mi4 b = mi4.b(2131232029, fg6.M0(2131750771, null), false);
        b.c = new View.OnClickListener(this) {
            public final vi4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                vi4 vi4Var = this.b;
                switch (b2) {
                    case 0:
                        vi4Var.q0();
                        return;
                    case 1:
                        vi4Var.A0(true);
                        return;
                    case 2:
                        vi4Var.e = true;
                        vi4Var.C0();
                        return;
                    case 3:
                        vi4Var.A0(false);
                        return;
                    case 4:
                        vi4Var.f = true;
                        vi4Var.C0();
                        return;
                    default:
                        wg7 wg7Var = vi4Var.r;
                        if (wg7Var != null && wg7Var.c()) {
                            tq4.W0(vi4Var, wg7Var.a, new vh4(vi4Var, (byte) 0));
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vi4Var.getParentActivity());
                        String M032 = fg6.M0(2131750748, null);
                        wd wdVar = alertDialog$Builder.a;
                        wdVar.S = M032;
                        wdVar.U = fg6.M0(2131750747, null);
                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                        alertDialog$Builder.j(fg6.M0(2131751556, null), new sh4(vi4Var, (byte) 2));
                        vi4Var.showDialog(wdVar);
                        TextView textView = (TextView) wdVar.f(-1);
                        if (textView != null) {
                            qwb.X(textView, svb.q7, null);
                            return;
                        }
                        return;
                }
            }
        };
        arrayList4.add(b);
        int i3 = this.E;
        int i4 = qh7.w5;
        if ((i3 & 1) != 0) {
            arrayList4.add(mi4.c(1, fg6.M0(2131750749, null), "contacts", true));
        }
        if ((this.E & 2) != 0) {
            arrayList4.add(mi4.c(2, fg6.M0(2131750676, null), "non_contacts", true));
        }
        if ((this.E & 4) != 0) {
            arrayList4.add(mi4.c(4, fg6.M0(2131750732, null), "groups", true));
        }
        if ((this.E & 8) != 0) {
            arrayList4.add(mi4.c(8, fg6.M0(2131750758, null), "channels", true));
        }
        if ((this.E & 16) != 0) {
            arrayList4.add(mi4.c(16, fg6.M0(2131750759, null), "bots", true));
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
                ?? maVar3 = new ma(1, false);
                maVar3.g = true;
                maVar3.h = longValue;
                arrayList4.add(maVar3);
                i6++;
                i5 = i7;
            }
            i = i5;
            if (size2 != arrayList2.size()) {
                mi4 b2 = mi4.b(2131230874, fg6.G(this.G.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                b2.c = new View.OnClickListener(this) {
                    public final vi4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b22 = r2;
                        vi4 vi4Var = this.b;
                        switch (b22) {
                            case 0:
                                vi4Var.q0();
                                return;
                            case 1:
                                vi4Var.A0(true);
                                return;
                            case 2:
                                vi4Var.e = true;
                                vi4Var.C0();
                                return;
                            case 3:
                                vi4Var.A0(false);
                                return;
                            case 4:
                                vi4Var.f = true;
                                vi4Var.C0();
                                return;
                            default:
                                wg7 wg7Var = vi4Var.r;
                                if (wg7Var != null && wg7Var.c()) {
                                    tq4.W0(vi4Var, wg7Var.a, new vh4(vi4Var, (byte) 0));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vi4Var.getParentActivity());
                                String M032 = fg6.M0(2131750748, null);
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.S = M032;
                                wdVar.U = fg6.M0(2131750747, null);
                                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                alertDialog$Builder.j(fg6.M0(2131751556, null), new sh4(vi4Var, (byte) 2));
                                vi4Var.showDialog(wdVar);
                                TextView textView = (TextView) wdVar.f(-1);
                                if (textView != null) {
                                    qwb.X(textView, svb.q7, null);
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
        arrayList4.add(mi4.d(fg6.M0(2131750730, null)));
        wg7 wg7Var = this.r;
        if (!wg7Var.c()) {
            String M04 = fg6.M0(2131750736, null);
            ?? maVar4 = new ma(0, false);
            maVar4.d = M04;
            arrayList4.add(maVar4);
            mi4 b3 = mi4.b(2131232029, fg6.M0(2131750673, null), false);
            b3.c = new View.OnClickListener(this) {
                public final vi4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b22 = r2;
                    vi4 vi4Var = this.b;
                    switch (b22) {
                        case 0:
                            vi4Var.q0();
                            return;
                        case 1:
                            vi4Var.A0(true);
                            return;
                        case 2:
                            vi4Var.e = true;
                            vi4Var.C0();
                            return;
                        case 3:
                            vi4Var.A0(false);
                            return;
                        case 4:
                            vi4Var.f = true;
                            vi4Var.C0();
                            return;
                        default:
                            wg7 wg7Var2 = vi4Var.r;
                            if (wg7Var2 != null && wg7Var2.c()) {
                                tq4.W0(vi4Var, wg7Var2.a, new vh4(vi4Var, (byte) 0));
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vi4Var.getParentActivity());
                            String M032 = fg6.M0(2131750748, null);
                            wd wdVar = alertDialog$Builder.a;
                            wdVar.S = M032;
                            wdVar.U = fg6.M0(2131750747, null);
                            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                            alertDialog$Builder.j(fg6.M0(2131751556, null), new sh4(vi4Var, (byte) 2));
                            vi4Var.showDialog(wdVar);
                            TextView textView = (TextView) wdVar.f(-1);
                            if (textView != null) {
                                qwb.X(textView, svb.q7, null);
                                return;
                            }
                            return;
                    }
                }
            };
            arrayList4.add(b3);
            int i8 = this.E;
            int i9 = qh7.w5;
            if ((i8 & 32) != 0) {
                arrayList4.add(mi4.c(32, fg6.M0(2131750694, null), "muted", false));
            }
            if ((this.E & 64) != 0) {
                arrayList4.add(mi4.c(64, fg6.M0(2131750675, null), "read", false));
            }
            if ((this.E & 128) != 0) {
                arrayList4.add(mi4.c(128, fg6.M0(2131750762, null), "archived", false));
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
                    ?? maVar5 = new ma(1, false);
                    maVar5.g = false;
                    maVar5.h = longValue2;
                    arrayList4.add(maVar5);
                    i10++;
                }
                if (size != arrayList.size()) {
                    mi4 b4 = mi4.b(2131230874, fg6.G(this.H.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                    b4.c = new View.OnClickListener(this) {
                        public final vi4 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b22 = r2;
                            vi4 vi4Var = this.b;
                            switch (b22) {
                                case 0:
                                    vi4Var.q0();
                                    return;
                                case 1:
                                    vi4Var.A0(true);
                                    return;
                                case 2:
                                    vi4Var.e = true;
                                    vi4Var.C0();
                                    return;
                                case 3:
                                    vi4Var.A0(false);
                                    return;
                                case 4:
                                    vi4Var.f = true;
                                    vi4Var.C0();
                                    return;
                                default:
                                    wg7 wg7Var2 = vi4Var.r;
                                    if (wg7Var2 != null && wg7Var2.c()) {
                                        tq4.W0(vi4Var, wg7Var2.a, new vh4(vi4Var, (byte) 0));
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vi4Var.getParentActivity());
                                    String M032 = fg6.M0(2131750748, null);
                                    wd wdVar = alertDialog$Builder.a;
                                    wdVar.S = M032;
                                    wdVar.U = fg6.M0(2131750747, null);
                                    alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                                    alertDialog$Builder.j(fg6.M0(2131751556, null), new sh4(vi4Var, (byte) 2));
                                    vi4Var.showDialog(wdVar);
                                    TextView textView = (TextView) wdVar.f(-1);
                                    if (textView != null) {
                                        qwb.X(textView, svb.q7, null);
                                        return;
                                    }
                                    return;
                            }
                        }
                    };
                    arrayList4.add(b4);
                }
            }
            arrayList4.add(mi4.d(fg6.M0(2131750735, null)));
        }
        if (getMessagesController().o4 || !getUserConfig().p()) {
            arrayList4.add(new ma(9, false));
            arrayList4.add(new ma(10, false));
            arrayList4.add(mi4.d(fg6.M0(2131750574, null)));
        }
        ArrayList arrayList5 = this.M;
        if (arrayList5.isEmpty()) {
            String M05 = fg6.M0(2131750661, null);
            ?? maVar6 = new ma(0, false);
            maVar6.d = M05;
            maVar6.f = true;
            arrayList4.add(maVar6);
            arrayList4.add(mi4.b(2131232038, fg6.M0(2131750660, null), false));
            arrayList4.add(mi4.d(fg6.M0(2131750701, null)));
        } else {
            String M06 = fg6.M0(2131750703, null);
            ?? maVar7 = new ma(0, false);
            maVar7.d = M06;
            maVar7.f = true;
            arrayList4.add(maVar7);
            arrayList4.add(new ma(8, false));
            for (int i11 = 0; i11 < arrayList5.size(); i11++) {
                ?? maVar8 = new ma(7, false);
                maVar8.m = (TL_chatlists.TL_exportedChatlistInvite) arrayList5.get(i11);
                arrayList4.add(maVar8);
            }
            if (wg7Var.c()) {
                M0 = fg6.M0(2131750701, null);
            } else {
                M0 = fg6.M0(2131750702, null);
            }
            arrayList4.add(mi4.d(M0));
        }
        if (!this.s) {
            mi4 b5 = mi4.b(0, fg6.M0(2131750748, null), true);
            b5.c = new View.OnClickListener(this) {
                public final vi4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b22 = r2;
                    vi4 vi4Var = this.b;
                    switch (b22) {
                        case 0:
                            vi4Var.q0();
                            return;
                        case 1:
                            vi4Var.A0(true);
                            return;
                        case 2:
                            vi4Var.e = true;
                            vi4Var.C0();
                            return;
                        case 3:
                            vi4Var.A0(false);
                            return;
                        case 4:
                            vi4Var.f = true;
                            vi4Var.C0();
                            return;
                        default:
                            wg7 wg7Var2 = vi4Var.r;
                            if (wg7Var2 != null && wg7Var2.c()) {
                                tq4.W0(vi4Var, wg7Var2.a, new vh4(vi4Var, (byte) 0));
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vi4Var.getParentActivity());
                            String M032 = fg6.M0(2131750748, null);
                            wd wdVar = alertDialog$Builder.a;
                            wdVar.S = M032;
                            wdVar.U = fg6.M0(2131750747, null);
                            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                            alertDialog$Builder.j(fg6.M0(2131751556, null), new sh4(vi4Var, (byte) 2));
                            vi4Var.showDialog(wdVar);
                            TextView textView = (TextView) wdVar.f(-1);
                            if (textView != null) {
                                qwb.X(textView, svb.q7, null);
                                return;
                            }
                            return;
                    }
                }
            };
            arrayList4.add(b5);
            arrayList4.add(mi4.d(null));
        }
        si4 si4Var = this.b;
        if (si4Var != null) {
            si4Var.E(arrayList3, arrayList4);
        }
    }

    public final void D0() {
        int attachedScrapChildCount;
        View P;
        try {
            if (this.a != null) {
                int x0 = svb.x0(null, svb.y6, false);
                int x02 = svb.x0(null, svb.Xl, false);
                if (x0 != this.W || x02 != this.X) {
                    this.W = x0;
                    this.X = x02;
                    for (int i = 0; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.a.getChildCount();
                        } else {
                            xu xuVar = this.a;
                            if (i == 1) {
                                attachedScrapChildCount = xuVar.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = xuVar.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = xuVar.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                P = this.a.getChildAt(i2);
                            } else {
                                xu xuVar2 = this.a;
                                if (i == 1) {
                                    P = xuVar2.X(i2);
                                } else if (i == 2) {
                                    P = xuVar2.Q(i2);
                                } else {
                                    P = xuVar2.P(i2);
                                }
                            }
                            if (P instanceof ric) {
                                ric ricVar = (ric) P;
                                ricVar.b0 = true;
                                ricVar.R = x0;
                                ricVar.S = x02;
                                if (i != 0) {
                                    ((ric) P).i(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.y6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.m6));
        hashSet.add(Integer.valueOf(svb.ji));
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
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
        ata ataVar = this.simpleActionBar;
        wg7 wg7Var = this.r;
        if (z) {
            ataVar.setTitle(fg6.M0(2131750686, null));
        } else {
            Paint.FontMetricsInt titleFontMetricsInt = ataVar.getTitleFontMetricsInt();
            this.simpleActionBar.setTitle(k97.C5(yx3.m(wg7Var.b, titleFontMetricsInt, false, null, 0), wg7Var.c, titleFontMetricsInt, false));
            ata ataVar2 = this.simpleActionBar;
            if (ataVar2 != null) {
                int i3 = 26;
                if (ataVar2.getTitleTextView() != null) {
                    tta titleTextView = this.simpleActionBar.getTitleTextView();
                    if (this.y) {
                        i = 0;
                    } else {
                        i = 26;
                    }
                    titleTextView.setEmojiCacheType(i);
                }
                if (this.simpleActionBar.getTitleTextView2() != null) {
                    tta titleTextView2 = this.simpleActionBar.getTitleTextView2();
                    if (this.y) {
                        i3 = 0;
                    }
                    titleTextView2.setEmojiCacheType(i3);
                }
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new jp2(this, (byte) 16));
        ata ataVar3 = this.simpleActionBar;
        if (this.s) {
            i2 = 2131751711;
        } else {
            i2 = 2131745619;
        }
        this.c = ataVar3.C(1, fg6.M0(i2, null), null, null);
        ca1 ca1Var = new ca1((byte) 2, context, this);
        this.fragmentView = ca1Var;
        xu xuVar = new xu((byte) 17, context, this);
        this.a = xuVar;
        xuVar.y1();
        this.a.setLayoutManager(new l96(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        ca1Var.addView(this.a, n0f.c(-1.0f, -1));
        xu xuVar2 = this.a;
        si4 si4Var = new si4(this, context);
        this.b = si4Var;
        xuVar2.setAdapter(si4Var);
        this.a.setOnItemClickListener(new u(this, (byte) 27));
        this.a.setOnItemLongClickListener(new sh4(this, (byte) 1));
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63.h);
        ee3Var.n(350L);
        this.a.setItemAnimator(ee3Var);
        this.a.setOnScrollListener(new lq2(this, (byte) 11));
        l0(false);
        if (!this.O && wg7Var != null && wg7Var.c()) {
            this.O = true;
            TL_chatlists.TL_chatlists_getExportedInvites tL_chatlists_getExportedInvites = new TL_chatlists.TL_chatlists_getExportedInvites();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tL_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = wg7Var.a;
            this.N = getConnectionsManager().sendRequest(tL_chatlists_getExportedInvites, new xh4(this, (byte) 0));
        }
        return this.fragmentView;
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        xb2 xb2Var = new xb2(this, (byte) 4);
        arrayList.add(new swb(this.a, 16, new Class[]{vj5.class, ksb.class, ric.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
        arrayList.add(new swb(this.a, 262144, new Class[]{ksb.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.p7));
        arrayList.add(new swb(this.a, 262144, new Class[]{ksb.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.q6));
        arrayList.add(new swb(this.a, 262144, new Class[]{ksb.class}, new String[]{"ImageView"}, (Drawable[]) null, (rwb) null, svb.N6));
        arrayList.add(new swb(this.a, 0, new Class[]{ric.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, xb2Var, svb.n6));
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
                wd wdVar = alertDialog$Builder.a;
                if (z2) {
                    wdVar.S = fg6.M0(2131750741, null);
                    wdVar.U = fg6.M0(2131750743, null);
                    alertDialog$Builder.j(fg6.M0(2131750742, null), new sh4(this, (byte) 0));
                } else {
                    wdVar.S = fg6.M0(2131750740, null);
                    wdVar.U = fg6.M0(2131750744, null);
                    alertDialog$Builder.j(fg6.M0(2131754201, null), new sh4(this, (byte) 3));
                }
                alertDialog$Builder.g(fg6.M0(2131747255, null), new sh4(this, (byte) 4));
                showDialog(wdVar);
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
            if ((this.E & qh7.x5) == 0 && this.G.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2 && !this.s) {
                this.h = false;
                wg7 wg7Var = this.r;
                if (wg7Var.h.size() != this.G.size()) {
                    this.h = true;
                }
                if (wg7Var.i.size() != this.H.size()) {
                    this.h = true;
                }
                if (wg7Var.m != this.F) {
                    this.h = true;
                }
                if (!this.h) {
                    Collections.sort(wg7Var.h);
                    Collections.sort(this.G);
                    if (!wg7Var.h.equals(this.G)) {
                        this.h = true;
                    }
                    Collections.sort(wg7Var.i);
                    Collections.sort(this.H);
                    if (!wg7Var.i.equals(this.H)) {
                        this.h = true;
                    }
                }
                if (wg7Var.n == (!this.y) && TextUtils.equals(wg7Var.b, this.x) && wg7Var.g == this.E) {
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
                int i2 = qh7.x5;
                int i3 = i & i2;
                String str = "";
                if ((i3 & i2) == i2) {
                    if ((i & 64) != 0) {
                        M0 = fg6.M0(2131750688, null);
                    } else {
                        if ((i & 32) != 0) {
                            M0 = fg6.M0(2131750689, null);
                        }
                        M0 = "";
                    }
                } else if ((i3 & 1) != 0) {
                    if ((i3 & (-2)) == 0) {
                        M0 = fg6.M0(2131750749, null);
                    }
                    M0 = "";
                } else if ((i3 & 2) != 0) {
                    if ((i3 & (-3)) == 0) {
                        M0 = fg6.M0(2131750676, null);
                    }
                    M0 = "";
                } else if ((i3 & 4) != 0) {
                    if ((i3 & (-5)) == 0) {
                        M0 = fg6.M0(2131750732, null);
                    }
                    M0 = "";
                } else if ((i3 & 16) != 0) {
                    if ((i3 & (-17)) == 0) {
                        M0 = fg6.M0(2131750759, null);
                    }
                    M0 = "";
                } else {
                    if ((i3 & 8) != 0 && (i3 & (-9)) == 0) {
                        M0 = fg6.M0(2131750758, null);
                    }
                    M0 = "";
                }
                if (M0.length() <= 12) {
                    str = M0;
                }
                this.x = str;
                ki4 ki4Var = this.J;
                if (ki4Var != null) {
                    ki4Var.e(um.cloneSpans(str, -1, ki4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                }
                ef9 L = this.a.L(this.d);
                if (L != null) {
                    this.b.y(L);
                }
            }
        }
    }

    public final void o0() {
        cu2 cu2Var;
        qh7 messagesController = getMessagesController();
        wg7 wg7Var = this.r;
        messagesController.z5(wg7Var);
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        for (int i = 0; i < wg7Var.h.size(); i++) {
            long longValue = ((Long) wg7Var.h.get(i)).longValue();
            if (longValue < 0 && j0(getMessagesController().M0(Long.valueOf(-longValue)))) {
                arrayList.add(getMessagesController().j1(longValue));
            }
        }
        if (getUserConfig().p()) {
            cu2Var = getMessagesController().n4.n1;
        } else {
            cu2Var = getMessagesController().n4.m1;
        }
        if (arrayList.size() > cu2Var.f()) {
            showDialog(new z86(4, this.currentAccount, null, getParentActivity(), this));
        } else if (!arrayList.isEmpty()) {
            TL_chatlists.TL_chatlists_exportChatlistInvite tL_chatlists_exportChatlistInvite = new TL_chatlists.TL_chatlists_exportChatlistInvite();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tL_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = wg7Var.a;
            tL_chatlists_exportChatlistInvite.peers = arrayList;
            tL_chatlists_exportChatlistInvite.title = "";
            getConnectionsManager().sendRequest(tL_chatlists_exportChatlistInvite, new xh4(this, (byte) 1));
        } else {
            rh4 rh4Var = new rh4(wg7Var, null);
            rh4Var.y = new vh4(this, (byte) 3);
            rh4Var.x = new vh4(this, (byte) 4);
            presentFragment(rh4Var);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        tv3 tv3Var;
        qi4 qi4Var = this.L;
        if (qi4Var != null && (tv3Var = qi4Var.b) != null && tv3Var.e) {
            if (z) {
                tv3Var.m(true);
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
        qi4 qi4Var;
        View view = this.fragmentView;
        if (view != null && (qi4Var = this.L) != null && qi4Var.b.e) {
            view.requestLayout();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        C0();
        y84 y84Var = this.U;
        if (y84Var != null) {
            y84Var.run();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        tv3 tv3Var;
        int themedColor;
        try {
            super.onThemeColorsChanged();
            D0();
            try {
                qi4 qi4Var = this.L;
                if (qi4Var != null && (tv3Var = qi4Var.b) != null && tv3Var.getEditText() != null && (themedColor = getThemedColor(svb.Di)) != this.V) {
                    this.V = themedColor;
                    this.L.b.getEditText().setEmojiColor(Integer.valueOf(themedColor));
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }

    public final void p0() {
        if (this.w) {
            this.w = false;
            Paint.FontMetricsInt titleFontMetricsInt = this.simpleActionBar.getTitleFontMetricsInt();
            wg7 wg7Var = this.r;
            Spannable C5 = k97.C5(yx3.m(wg7Var.b, titleFontMetricsInt, false, null, 0), wg7Var.c, titleFontMetricsInt, false);
            ata ataVar = this.simpleActionBar;
            ataVar.getClass();
            n63 n63Var = n63.h;
            if (!ataVar.N()) {
                ataVar.setTitle(C5);
                return;
            } else {
                ataVar.c.e(C5, true, 220L, n63Var);
                return;
            }
        }
        finishFragment();
    }

    public final void q0() {
        int i;
        int i2;
        this.y = !this.y;
        li4 li4Var = this.K;
        if (li4Var != null) {
            gj gjVar = li4Var.r;
            String str = null;
            if (n0(this.x)) {
                if (this.y) {
                    i2 = 2131750693;
                } else {
                    i2 = 2131750692;
                }
                str = fg6.M0(i2, null);
            }
            gjVar.setText(str);
        }
        jm.r(this.currentAccount, this.y);
        l0(true);
        ata ataVar = this.simpleActionBar;
        if (ataVar != null) {
            int i3 = 26;
            if (ataVar.getTitleTextView() != null) {
                tta titleTextView = this.simpleActionBar.getTitleTextView();
                if (this.y) {
                    i = 0;
                } else {
                    i = 26;
                }
                titleTextView.setEmojiCacheType(i);
            }
            if (this.simpleActionBar.getTitleTextView2() != null) {
                tta titleTextView2 = this.simpleActionBar.getTitleTextView2();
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
                    wg7 wg7Var = this.r;
                    int i2 = wg7Var.g;
                    int i3 = qh7.w5;
                    wg7Var.g = i2 & (-513);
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
        wg7 wg7Var;
        if (!this.T && (wg7Var = this.r) != null && wg7Var.c() && wg7Var.e()) {
            this.T = true;
            this.U = new y84(this, z, i, (byte) 1);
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
        uk5 uk5Var = this.S;
        if (uk5Var != null) {
            uk5Var.f(true);
            this.S = null;
        }
        y0(new wh4(this, (byte) 0), true);
    }

    public final void y0(Runnable runnable, boolean z) {
        CharSequence[] charSequenceArr = {this.x};
        z0(this.r, this.E, charSequenceArr[0].toString(), getMediaDataController().Y(charSequenceArr, false, true), true ^ this.y, this.F, this.G, this.H, this.I, this.s, false, this.h, true, z, this, new h24(this, runnable, (byte) 28));
    }
}
