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
public final class mh4 extends e {
    public int E;
    public int F;
    public ArrayList G;
    public ArrayList H;
    public final LongSparseIntArray I;
    public ah4 J;
    public bh4 K;
    public hh4 L;
    public final ArrayList M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final ArrayList Q;
    public float R;
    public lj5 S;
    public boolean T;
    public a84 U;
    public int V;
    public int W;
    public int X;
    public eu a;
    public jh4 b;
    public nqa c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final lf7 r;
    public boolean s;
    public boolean w;
    public CharSequence x;
    public boolean y;

    public mh4(lf7 lf7Var, ArrayList arrayList) {
        super(null);
        lf7 lf7Var2;
        this.d = -1;
        this.y = true;
        this.M = new ArrayList();
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.R = -5.0f;
        this.r = lf7Var;
        if (lf7Var == null) {
            lf7 lf7Var3 = new lf7();
            this.r = lf7Var3;
            lf7Var3.a = 2;
            while (true) {
                Object obj = getMessagesController().J0.get(this.r.a);
                lf7Var2 = this.r;
                if (obj == null) {
                    break;
                }
                lf7Var2.a++;
            }
            lf7Var2.b = "";
            lf7Var2.m = (int) (Math.random() * 8.0d);
            this.s = true;
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(gl.M(17.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.r.b);
        this.x = spannableStringBuilder;
        CharSequence m = zw3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
        this.x = m;
        this.x = a87.A5(m, this.r.c, textPaint.getFontMetricsInt(), false);
        boolean z = !this.r.n;
        this.y = z;
        vl.r(this.currentAccount, z);
        lf7 lf7Var4 = this.r;
        this.E = lf7Var4.g;
        this.F = lf7Var4.m;
        ArrayList arrayList2 = new ArrayList(this.r.h);
        this.G = arrayList2;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        this.H = new ArrayList(this.r.i);
        this.I = this.r.j.clone();
    }

    public static CharSequence D0(int i, String str, boolean z) {
        Context context;
        if (i >= 0) {
            SharedPreferences e1 = fg7.e1();
            if (!e1.getBoolean("n_" + i, false) && (context = a.b) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.append((CharSequence) "  ");
                SpannableString spannableString = new SpannableString("NEW");
                if (z) {
                    Drawable e = m00.e(context, 2131232277);
                    e.setBounds(0, -gl.M(8.0f), e.getIntrinsicWidth(), e.getIntrinsicHeight() - gl.M(8.0f));
                    spannableString.setSpan(new ImageSpan(e, 0), 0, spannableString.length(), 33);
                } else {
                    Drawable e2 = m00.e(context, 2131232275);
                    Drawable e3 = m00.e(context, 2131232276);
                    int w0 = ctb.w0(null, ctb.Ki, false);
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    e2.setColorFilter(new PorterDuffColorFilter(w0, mode));
                    e3.setColorFilter(new PorterDuffColorFilter(ctb.w0(null, ctb.Ji, false), mode));
                    co2 co2Var = new co2(e2, e3);
                    co2Var.setBounds(0, 0, co2Var.getIntrinsicWidth(), co2Var.getIntrinsicHeight());
                    spannableString.setSpan(new ImageSpan(co2Var, 0), 0, spannableString.length(), 33);
                }
                spannableStringBuilder.append((CharSequence) spannableString);
                return spannableStringBuilder;
            }
        }
        return str;
    }

    public static ysb a0(mh4 mh4Var) {
        return mh4Var.resourceProvider;
    }

    public static boolean i0(TLRPC.Chat chat) {
        if (!ae2.y(3, chat)) {
            if (!ae2.t0(chat) || chat.join_request) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean m0(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            gm[] gmVarArr = (gm[]) spanned.getSpans(0, spanned.length(), gm.class);
            if (gmVarArr != null && gmVarArr.length > 0) {
                return true;
            }
        }
        return false;
    }

    public static void u0(lf7 lf7Var, int i, String str, ArrayList arrayList, boolean z, int i2, ArrayList arrayList2, ArrayList arrayList3, boolean z2, boolean z3, boolean z4, boolean z5, e eVar, Runnable runnable) {
        if (lf7Var.g != i || z4) {
            lf7Var.e = -1;
            if (z5) {
                lf7Var.d = -1;
            }
        }
        lf7Var.g = i;
        lf7Var.b = str;
        lf7Var.c = arrayList;
        lf7Var.m = i2;
        lf7Var.i = arrayList3;
        lf7Var.h = arrayList2;
        lf7Var.n = z;
        if (z2) {
            fg7 messagesController = eVar.getMessagesController();
            HashSet hashSet = messagesController.o4;
            ArrayList arrayList4 = messagesController.G0;
            if (z3) {
                int size = arrayList4.size();
                int i3 = 254;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 = Math.min(i3, ((lf7) messagesController.G0.get(i4)).f);
                }
                lf7Var.f = i3 - 1;
                boolean d = ((lf7) messagesController.G0.get(0)).d();
                ArrayList arrayList5 = messagesController.G0;
                if (d) {
                    arrayList5.add(1, lf7Var);
                } else {
                    arrayList5.add(0, lf7Var);
                }
            } else {
                int size2 = arrayList4.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size2; i6++) {
                    i5 = Math.max(i5, ((lf7) messagesController.G0.get(i6)).f);
                }
                lf7Var.f = i5 + 1;
                messagesController.G0.add(lf7Var);
            }
            messagesController.J0.put(lf7Var.a, lf7Var);
            int i7 = lf7Var.a;
            if (i7 != 0 && hashSet.remove(Integer.valueOf(i7))) {
                messagesController.K4();
            }
            if (hashSet.contains(0)) {
                messagesController.h5(null);
            }
            if (messagesController.G0.size() == 1 && vja.m(messagesController.currentAccount) != 5) {
                vja.n1 = 5;
                a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", vja.n1).apply();
            }
            messagesController.q3();
        } else {
            eVar.getMessagesController().F3(lf7Var);
        }
        vi7 messagesStorage = eVar.getMessagesStorage();
        messagesStorage.a.c(new zu6(messagesStorage, lf7Var, z3, (byte) 5));
        if (z3) {
            TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
            ArrayList T0 = eVar.getMessagesController().T0();
            int size3 = T0.size();
            for (int i8 = 0; i8 < size3; i8 = of4.g(((lf7) T0.get(i8)).a, i8, 1, tL_messages_updateDialogFiltersOrder.order)) {
            }
            eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void w0(TLRPC.TL_error tL_error, e eVar, p31 p31Var) {
        if (tL_error != null && !TextUtils.isEmpty(tL_error.text)) {
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                new p76(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("PEERS_LIST_EMPTY".equals(tL_error.text)) {
                nsb.y(null, 2131750605, p31Var, null);
            } else if ("USER_CHANNELS_TOO_MUCH".equals(tL_error.text)) {
                nsb.y(null, 2131750604, p31Var, null);
            } else if ("CHANNELS_TOO_MUCH".equals(tL_error.text)) {
                new p76(5, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                new p76(12, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                new p76(13, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("INVITE_SLUG_EXPIRED".equals(tL_error.text)) {
                nsb.y(null, 2131747932, p31Var, null);
            } else if ("FILTER_INCLUDE_TOO_MUCH".equals(tL_error.text)) {
                new p76(4, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else if ("DIALOG_FILTERS_TOO_MUCH".equals(tL_error.text)) {
                new p76(3, eVar.getCurrentAccount(), null, eVar.getContext(), eVar).show();
            } else {
                nsb.y(null, 2131743526, p31Var, null);
            }
        }
    }

    public static void y0(final lf7 lf7Var, final int i, final String str, final ArrayList arrayList, final boolean z, final int i2, final ArrayList arrayList2, final ArrayList arrayList3, LongSparseIntArray longSparseIntArray, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final e eVar, final Runnable runnable) {
        ArrayList<TLRPC.InputPeer> arrayList4;
        ArrayList arrayList5;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        hd hdVar = null;
        int i3 = 3;
        int i4 = 0;
        if (z6) {
            hd hdVar2 = new hd(3, null, eVar.getParentActivity());
            hdVar2.j0 = false;
            hdVar2.show();
            hdVar = hdVar2;
        }
        TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
        tL_messages_updateDialogFilter.id = lf7Var.a;
        tL_messages_updateDialogFilter.flags |= 1;
        TLRPC.TL_dialogFilter tL_dialogFilter = new TLRPC.TL_dialogFilter();
        tL_messages_updateDialogFilter.filter = tL_dialogFilter;
        int i5 = fg7.s5;
        tL_dialogFilter.contacts = (i & 1) != 0;
        tL_dialogFilter.non_contacts = (i & 2) != 0;
        tL_dialogFilter.groups = (i & 4) != 0;
        tL_dialogFilter.broadcasts = (i & 8) != 0;
        tL_dialogFilter.bots = (i & 16) != 0;
        tL_dialogFilter.exclude_muted = (i & 32) != 0;
        tL_dialogFilter.exclude_read = (i & 64) != 0;
        tL_dialogFilter.exclude_archived = (i & 128) != 0;
        tL_dialogFilter.id = lf7Var.a;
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
        fg7 messagesController = eVar.getMessagesController();
        ArrayList arrayList6 = new ArrayList();
        if (longSparseIntArray.size() != 0) {
            int size = longSparseIntArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                long keyAt = longSparseIntArray.keyAt(i7);
                if (!bh3.B(keyAt)) {
                    arrayList6.add(Long.valueOf(keyAt));
                }
            }
            Collections.sort(arrayList6, new kg4(longSparseIntArray, (byte) 0));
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
                hd hdVar3 = hdVar;
                int i9 = size2;
                long longValue = l.longValue();
                if ((i8 != 0 || longSparseIntArray.indexOfKey(longValue) < 0) && !bh3.B(longValue)) {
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
                            if (ae2.T(M0)) {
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
                hdVar = hdVar3;
                size2 = i9;
                arrayList5 = arrayList7;
            }
            i8++;
            i3 = 3;
            i4 = 0;
        }
        final hd hdVar4 = hdVar;
        eVar.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                final boolean z7 = z6;
                final hd hdVar5 = hdVar4;
                final lf7 lf7Var2 = lf7Var;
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
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z13 = z7;
                        Runnable runnable3 = runnable2;
                        if (z13) {
                            hd hdVar6 = hdVar5;
                            if (hdVar6 != null) {
                                try {
                                    hdVar6.dismiss();
                                } catch (Exception e) {
                                    ae4.g(e, true);
                                }
                            }
                            mh4.u0(lf7Var2, i10, str2, arrayList8, z8, i11, arrayList9, arrayList10, z9, z10, z11, z12, eVar2, runnable3);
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
        u0(lf7Var, i, str, arrayList, z, i2, arrayList2, arrayList3, z2, z3, z4, z5, eVar, null);
    }

    public final void A0(ch4 ch4Var, CharSequence charSequence, Object obj, boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        hd hdVar = alertDialog$Builder.a;
        if (z) {
            hdVar.S = ve6.M0(2131750664, null);
            if (obj instanceof String) {
                hdVar.U = ve6.a0(null, null, 2131750665, charSequence);
            } else if (obj instanceof TLRPC.User) {
                hdVar.U = ve6.a0(null, null, 2131750663, charSequence);
            } else {
                hdVar.U = ve6.a0(null, null, 2131750666, charSequence);
            }
        } else {
            hdVar.S = ve6.M0(2131750669, null);
            if (obj instanceof String) {
                hdVar.U = ve6.a0(null, null, 2131750670, charSequence);
            } else if (obj instanceof TLRPC.User) {
                hdVar.U = ve6.a0(null, null, 2131750668, charSequence);
            } else {
                hdVar.U = ve6.a0(null, null, 2131750671, charSequence);
            }
        }
        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        alertDialog$Builder.j(ve6.M0(2131744504, null), new ah(this, ch4Var, z, (byte) 8));
        showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            aub.X(textView, ctb.q7, null);
        }
    }

    public final void B0() {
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
        String M02 = ve6.M0(2131750690, null);
        if (m0(this.x)) {
            if (this.y) {
                i2 = 2131750692;
            } else {
                i2 = 2131750691;
            }
            str = ve6.M0(i2, null);
        } else {
            str = null;
        }
        View.OnClickListener onClickListener = new View.OnClickListener(this) {
            public final mh4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                mh4 mh4Var = this.b;
                switch (b) {
                    case 0:
                        mh4Var.p0();
                        return;
                    case 1:
                        mh4Var.z0(true);
                        return;
                    case 2:
                        mh4Var.e = true;
                        mh4Var.B0();
                        return;
                    case 3:
                        mh4Var.z0(false);
                        return;
                    case 4:
                        mh4Var.f = true;
                        mh4Var.B0();
                        return;
                    default:
                        lf7 lf7Var = mh4Var.r;
                        if (lf7Var != null && lf7Var.c()) {
                            pp4.W0(mh4Var, lf7Var.a, new mg4(mh4Var, (byte) 0));
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mh4Var.getParentActivity());
                        String M03 = ve6.M0(2131750747, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M03;
                        hdVar.U = ve6.M0(2131750746, null);
                        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                        alertDialog$Builder.j(ve6.M0(2131751555, null), new jg4(mh4Var, (byte) 2));
                        mh4Var.showDialog(hdVar);
                        TextView textView = (TextView) hdVar.c(-1);
                        if (textView != null) {
                            aub.X(textView, ctb.q7, null);
                            return;
                        }
                        return;
                }
            }
        };
        ?? jaVar = new ja(11, false);
        jaVar.d = M02;
        jaVar.e = str;
        jaVar.c = onClickListener;
        arrayList4.add(jaVar);
        this.d = arrayList4.size();
        arrayList4.add(new ja(2, false));
        arrayList4.add(ch4.d(null));
        String M03 = ve6.M0(2131750730, null);
        ?? jaVar2 = new ja(0, false);
        jaVar2.d = M03;
        arrayList4.add(jaVar2);
        ch4 b = ch4.b(2131232029, ve6.M0(2131750770, null), false);
        b.c = new View.OnClickListener(this) {
            public final mh4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b2 = r2;
                mh4 mh4Var = this.b;
                switch (b2) {
                    case 0:
                        mh4Var.p0();
                        return;
                    case 1:
                        mh4Var.z0(true);
                        return;
                    case 2:
                        mh4Var.e = true;
                        mh4Var.B0();
                        return;
                    case 3:
                        mh4Var.z0(false);
                        return;
                    case 4:
                        mh4Var.f = true;
                        mh4Var.B0();
                        return;
                    default:
                        lf7 lf7Var = mh4Var.r;
                        if (lf7Var != null && lf7Var.c()) {
                            pp4.W0(mh4Var, lf7Var.a, new mg4(mh4Var, (byte) 0));
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mh4Var.getParentActivity());
                        String M032 = ve6.M0(2131750747, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M032;
                        hdVar.U = ve6.M0(2131750746, null);
                        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                        alertDialog$Builder.j(ve6.M0(2131751555, null), new jg4(mh4Var, (byte) 2));
                        mh4Var.showDialog(hdVar);
                        TextView textView = (TextView) hdVar.c(-1);
                        if (textView != null) {
                            aub.X(textView, ctb.q7, null);
                            return;
                        }
                        return;
                }
            }
        };
        arrayList4.add(b);
        int i3 = this.E;
        int i4 = fg7.s5;
        if ((i3 & 1) != 0) {
            arrayList4.add(ch4.c(1, ve6.M0(2131750748, null), "contacts", true));
        }
        if ((this.E & 2) != 0) {
            arrayList4.add(ch4.c(2, ve6.M0(2131750675, null), "non_contacts", true));
        }
        if ((this.E & 4) != 0) {
            arrayList4.add(ch4.c(4, ve6.M0(2131750731, null), "groups", true));
        }
        if ((this.E & 8) != 0) {
            arrayList4.add(ch4.c(8, ve6.M0(2131750757, null), "channels", true));
        }
        if ((this.E & 16) != 0) {
            arrayList4.add(ch4.c(16, ve6.M0(2131750758, null), "bots", true));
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
                ?? jaVar3 = new ja(1, false);
                jaVar3.g = true;
                jaVar3.h = longValue;
                arrayList4.add(jaVar3);
                i6++;
                i5 = i7;
            }
            i = i5;
            if (size2 != arrayList2.size()) {
                ch4 b2 = ch4.b(2131230874, ve6.G(this.G.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                b2.c = new View.OnClickListener(this) {
                    public final mh4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b22 = r2;
                        mh4 mh4Var = this.b;
                        switch (b22) {
                            case 0:
                                mh4Var.p0();
                                return;
                            case 1:
                                mh4Var.z0(true);
                                return;
                            case 2:
                                mh4Var.e = true;
                                mh4Var.B0();
                                return;
                            case 3:
                                mh4Var.z0(false);
                                return;
                            case 4:
                                mh4Var.f = true;
                                mh4Var.B0();
                                return;
                            default:
                                lf7 lf7Var = mh4Var.r;
                                if (lf7Var != null && lf7Var.c()) {
                                    pp4.W0(mh4Var, lf7Var.a, new mg4(mh4Var, (byte) 0));
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mh4Var.getParentActivity());
                                String M032 = ve6.M0(2131750747, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M032;
                                hdVar.U = ve6.M0(2131750746, null);
                                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                                alertDialog$Builder.j(ve6.M0(2131751555, null), new jg4(mh4Var, (byte) 2));
                                mh4Var.showDialog(hdVar);
                                TextView textView = (TextView) hdVar.c(-1);
                                if (textView != null) {
                                    aub.X(textView, ctb.q7, null);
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
        arrayList4.add(ch4.d(ve6.M0(2131750729, null)));
        lf7 lf7Var = this.r;
        if (!lf7Var.c()) {
            String M04 = ve6.M0(2131750735, null);
            ?? jaVar4 = new ja(0, false);
            jaVar4.d = M04;
            arrayList4.add(jaVar4);
            ch4 b3 = ch4.b(2131232029, ve6.M0(2131750672, null), false);
            b3.c = new View.OnClickListener(this) {
                public final mh4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b22 = r2;
                    mh4 mh4Var = this.b;
                    switch (b22) {
                        case 0:
                            mh4Var.p0();
                            return;
                        case 1:
                            mh4Var.z0(true);
                            return;
                        case 2:
                            mh4Var.e = true;
                            mh4Var.B0();
                            return;
                        case 3:
                            mh4Var.z0(false);
                            return;
                        case 4:
                            mh4Var.f = true;
                            mh4Var.B0();
                            return;
                        default:
                            lf7 lf7Var2 = mh4Var.r;
                            if (lf7Var2 != null && lf7Var2.c()) {
                                pp4.W0(mh4Var, lf7Var2.a, new mg4(mh4Var, (byte) 0));
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mh4Var.getParentActivity());
                            String M032 = ve6.M0(2131750747, null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M032;
                            hdVar.U = ve6.M0(2131750746, null);
                            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                            alertDialog$Builder.j(ve6.M0(2131751555, null), new jg4(mh4Var, (byte) 2));
                            mh4Var.showDialog(hdVar);
                            TextView textView = (TextView) hdVar.c(-1);
                            if (textView != null) {
                                aub.X(textView, ctb.q7, null);
                                return;
                            }
                            return;
                    }
                }
            };
            arrayList4.add(b3);
            int i8 = this.E;
            int i9 = fg7.s5;
            if ((i8 & 32) != 0) {
                arrayList4.add(ch4.c(32, ve6.M0(2131750693, null), "muted", false));
            }
            if ((this.E & 64) != 0) {
                arrayList4.add(ch4.c(64, ve6.M0(2131750674, null), "read", false));
            }
            if ((this.E & 128) != 0) {
                arrayList4.add(ch4.c(128, ve6.M0(2131750761, null), "archived", false));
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
                    ?? jaVar5 = new ja(1, false);
                    jaVar5.g = false;
                    jaVar5.h = longValue2;
                    arrayList4.add(jaVar5);
                    i10++;
                }
                if (size != arrayList.size()) {
                    ch4 b4 = ch4.b(2131230874, ve6.G(this.H.size() - 5, "FilterShowMoreChats", new Object[0]), false);
                    b4.c = new View.OnClickListener(this) {
                        public final mh4 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b22 = r2;
                            mh4 mh4Var = this.b;
                            switch (b22) {
                                case 0:
                                    mh4Var.p0();
                                    return;
                                case 1:
                                    mh4Var.z0(true);
                                    return;
                                case 2:
                                    mh4Var.e = true;
                                    mh4Var.B0();
                                    return;
                                case 3:
                                    mh4Var.z0(false);
                                    return;
                                case 4:
                                    mh4Var.f = true;
                                    mh4Var.B0();
                                    return;
                                default:
                                    lf7 lf7Var2 = mh4Var.r;
                                    if (lf7Var2 != null && lf7Var2.c()) {
                                        pp4.W0(mh4Var, lf7Var2.a, new mg4(mh4Var, (byte) 0));
                                        return;
                                    }
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mh4Var.getParentActivity());
                                    String M032 = ve6.M0(2131750747, null);
                                    hd hdVar = alertDialog$Builder.a;
                                    hdVar.S = M032;
                                    hdVar.U = ve6.M0(2131750746, null);
                                    alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                                    alertDialog$Builder.j(ve6.M0(2131751555, null), new jg4(mh4Var, (byte) 2));
                                    mh4Var.showDialog(hdVar);
                                    TextView textView = (TextView) hdVar.c(-1);
                                    if (textView != null) {
                                        aub.X(textView, ctb.q7, null);
                                        return;
                                    }
                                    return;
                            }
                        }
                    };
                    arrayList4.add(b4);
                }
            }
            arrayList4.add(ch4.d(ve6.M0(2131750734, null)));
        }
        if (getMessagesController().m4 || !getUserConfig().p()) {
            arrayList4.add(new ja(9, false));
            arrayList4.add(new ja(10, false));
            arrayList4.add(ch4.d(ve6.M0(2131750573, null)));
        }
        ArrayList arrayList5 = this.M;
        if (arrayList5.isEmpty()) {
            String M05 = ve6.M0(2131750660, null);
            ?? jaVar6 = new ja(0, false);
            jaVar6.d = M05;
            jaVar6.f = true;
            arrayList4.add(jaVar6);
            arrayList4.add(ch4.b(2131232038, ve6.M0(2131750659, null), false));
            arrayList4.add(ch4.d(ve6.M0(2131750700, null)));
        } else {
            String M06 = ve6.M0(2131750702, null);
            ?? jaVar7 = new ja(0, false);
            jaVar7.d = M06;
            jaVar7.f = true;
            arrayList4.add(jaVar7);
            arrayList4.add(new ja(8, false));
            for (int i11 = 0; i11 < arrayList5.size(); i11++) {
                ?? jaVar8 = new ja(7, false);
                jaVar8.m = (TL_chatlists.TL_exportedChatlistInvite) arrayList5.get(i11);
                arrayList4.add(jaVar8);
            }
            if (lf7Var.c()) {
                M0 = ve6.M0(2131750700, null);
            } else {
                M0 = ve6.M0(2131750701, null);
            }
            arrayList4.add(ch4.d(M0));
        }
        if (!this.s) {
            ch4 b5 = ch4.b(0, ve6.M0(2131750747, null), true);
            b5.c = new View.OnClickListener(this) {
                public final mh4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b22 = r2;
                    mh4 mh4Var = this.b;
                    switch (b22) {
                        case 0:
                            mh4Var.p0();
                            return;
                        case 1:
                            mh4Var.z0(true);
                            return;
                        case 2:
                            mh4Var.e = true;
                            mh4Var.B0();
                            return;
                        case 3:
                            mh4Var.z0(false);
                            return;
                        case 4:
                            mh4Var.f = true;
                            mh4Var.B0();
                            return;
                        default:
                            lf7 lf7Var2 = mh4Var.r;
                            if (lf7Var2 != null && lf7Var2.c()) {
                                pp4.W0(mh4Var, lf7Var2.a, new mg4(mh4Var, (byte) 0));
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mh4Var.getParentActivity());
                            String M032 = ve6.M0(2131750747, null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M032;
                            hdVar.U = ve6.M0(2131750746, null);
                            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                            alertDialog$Builder.j(ve6.M0(2131751555, null), new jg4(mh4Var, (byte) 2));
                            mh4Var.showDialog(hdVar);
                            TextView textView = (TextView) hdVar.c(-1);
                            if (textView != null) {
                                aub.X(textView, ctb.q7, null);
                                return;
                            }
                            return;
                    }
                }
            };
            arrayList4.add(b5);
            arrayList4.add(ch4.d(null));
        }
        jh4 jh4Var = this.b;
        if (jh4Var != null) {
            jh4Var.E(arrayList3, arrayList4);
        }
    }

    public final void C0() {
        int attachedScrapChildCount;
        View P;
        try {
            if (this.a != null) {
                int w0 = ctb.w0(null, ctb.y6, false);
                int w02 = ctb.w0(null, ctb.Zl, false);
                if (w0 != this.W || w02 != this.X) {
                    this.W = w0;
                    this.X = w02;
                    for (int i = 0; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.a.getChildCount();
                        } else {
                            eu euVar = this.a;
                            if (i == 1) {
                                attachedScrapChildCount = euVar.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = euVar.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = euVar.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                P = this.a.getChildAt(i2);
                            } else {
                                eu euVar2 = this.a;
                                if (i == 1) {
                                    P = euVar2.X(i2);
                                } else if (i == 2) {
                                    P = euVar2.Q(i2);
                                } else {
                                    P = euVar2.P(i2);
                                }
                            }
                            if (P instanceof yfc) {
                                yfc yfcVar = (yfc) P;
                                yfcVar.b0 = true;
                                yfcVar.R = w0;
                                yfcVar.S = w02;
                                if (i != 0) {
                                    ((yfc) P).i(0);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.U7));
        hashSet.add(Integer.valueOf(ctb.T7));
        hashSet.add(Integer.valueOf(ctb.S7));
        hashSet.add(Integer.valueOf(ctb.R7));
        hashSet.add(Integer.valueOf(ctb.Q7));
        hashSet.add(Integer.valueOf(ctb.P7));
        hashSet.add(Integer.valueOf(ctb.O7));
        hashSet.add(Integer.valueOf(ctb.J7));
        hashSet.add(Integer.valueOf(ctb.y6));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.m6));
        hashSet.add(Integer.valueOf(ctb.li));
        hashSet.add(Integer.valueOf(ctb.B6));
        hashSet.add(Integer.valueOf(ctb.L6));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
    }

    @Override
    public final boolean canBeginSlide() {
        return j0(true);
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        boolean z = this.s;
        kqa kqaVar = this.simpleActionBar;
        lf7 lf7Var = this.r;
        if (z) {
            kqaVar.setTitle(ve6.M0(2131750685, null));
        } else {
            Paint.FontMetricsInt titleFontMetricsInt = kqaVar.getTitleFontMetricsInt();
            this.simpleActionBar.setTitle(a87.A5(zw3.m(lf7Var.b, titleFontMetricsInt, false, null, 0), lf7Var.c, titleFontMetricsInt, false));
            kqa kqaVar2 = this.simpleActionBar;
            if (kqaVar2 != null) {
                int i3 = 26;
                if (kqaVar2.getTitleTextView() != null) {
                    dra titleTextView = this.simpleActionBar.getTitleTextView();
                    if (this.y) {
                        i = 0;
                    } else {
                        i = 26;
                    }
                    titleTextView.setEmojiCacheType(i);
                }
                if (this.simpleActionBar.getTitleTextView2() != null) {
                    dra titleTextView2 = this.simpleActionBar.getTitleTextView2();
                    if (this.y) {
                        i3 = 0;
                    }
                    titleTextView2.setEmojiCacheType(i3);
                }
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 16));
        kqa kqaVar3 = this.simpleActionBar;
        if (this.s) {
            i2 = 2131751710;
        } else {
            i2 = 2131745666;
        }
        this.c = kqaVar3.C(1, ve6.M0(i2, null), null, null);
        k91 k91Var = new k91((byte) 2, context, this);
        this.fragmentView = k91Var;
        eu euVar = new eu((byte) 17, context, this);
        this.a = euVar;
        euVar.x1();
        this.a.setLayoutManager(new b86(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        k91Var.addView(this.a, uxe.c(-1.0f, -1));
        eu euVar2 = this.a;
        jh4 jh4Var = new jh4(this, context);
        this.b = jh4Var;
        euVar2.setAdapter(jh4Var);
        this.a.setOnItemClickListener(new u(this, (byte) 27));
        this.a.setOnItemLongClickListener(new jg4(this, (byte) 1));
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        this.a.setItemAnimator(fd3Var);
        this.a.setOnScrollListener(new tp2(this, (byte) 11));
        k0(false);
        if (!this.O && lf7Var != null && lf7Var.c()) {
            this.O = true;
            TL_chatlists.TL_chatlists_getExportedInvites tL_chatlists_getExportedInvites = new TL_chatlists.TL_chatlists_getExportedInvites();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tL_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = lf7Var.a;
            this.N = getConnectionsManager().sendRequest(tL_chatlists_getExportedInvites, new og4(this, (byte) 0));
        }
        return this.fragmentView;
    }

    @Override
    public final tb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fb2 fb2Var = new fb2(this, (byte) 4);
        arrayList.add(new cub(this.a, 16, new Class[]{mi5.class, vpb.class, yfc.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.d6));
        arrayList.add(new cub(this.a, 262144, new Class[]{vpb.class}, new String[]{"textView"}, (Drawable[]) null, (bub) null, ctb.p7));
        arrayList.add(new cub(this.a, 262144, new Class[]{vpb.class}, new String[]{"textView"}, (Drawable[]) null, (bub) null, ctb.q6));
        arrayList.add(new cub(this.a, 262144, new Class[]{vpb.class}, new String[]{"ImageView"}, (Drawable[]) null, (bub) null, ctb.N6));
        arrayList.add(new cub(this.a, 0, new Class[]{yfc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fb2Var, ctb.n6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0(boolean z) {
        if (this.c.x.f) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                boolean z2 = this.s;
                hd hdVar = alertDialog$Builder.a;
                if (z2) {
                    hdVar.S = ve6.M0(2131750740, null);
                    hdVar.U = ve6.M0(2131750742, null);
                    alertDialog$Builder.j(ve6.M0(2131750741, null), new jg4(this, (byte) 0));
                } else {
                    hdVar.S = ve6.M0(2131750739, null);
                    hdVar.U = ve6.M0(2131750743, null);
                    alertDialog$Builder.j(ve6.M0(2131754201, null), new jg4(this, (byte) 3));
                }
                alertDialog$Builder.g(ve6.M0(2131747299, null), new jg4(this, (byte) 4));
                showDialog(hdVar);
            }
            return false;
        }
        return true;
    }

    public final void k0(boolean z) {
        boolean z2;
        boolean z3 = true;
        if (!TextUtils.isEmpty(this.x) && this.x.length() <= 12) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if ((this.E & fg7.t5) == 0 && this.G.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2 && !this.s) {
                this.h = false;
                lf7 lf7Var = this.r;
                if (lf7Var.h.size() != this.G.size()) {
                    this.h = true;
                }
                if (lf7Var.i.size() != this.H.size()) {
                    this.h = true;
                }
                if (lf7Var.m != this.F) {
                    this.h = true;
                }
                if (!this.h) {
                    Collections.sort(lf7Var.h);
                    Collections.sort(this.G);
                    if (!lf7Var.h.equals(this.G)) {
                        this.h = true;
                    }
                    Collections.sort(lf7Var.i);
                    Collections.sort(this.H);
                    if (!lf7Var.i.equals(this.H)) {
                        this.h = true;
                    }
                }
                if (lf7Var.n == (!this.y) && TextUtils.equals(lf7Var.b, this.x) && lf7Var.g == this.E) {
                    z3 = this.h;
                }
                z2 = z3;
            }
        }
        this.c.a(z2, z);
    }

    public final void l0() {
        String M0;
        if (this.s) {
            if (TextUtils.isEmpty(this.x) || !this.n) {
                int i = this.E;
                int i2 = fg7.t5;
                int i3 = i & i2;
                String str = "";
                if ((i3 & i2) == i2) {
                    if ((i & 64) != 0) {
                        M0 = ve6.M0(2131750687, null);
                    } else {
                        if ((i & 32) != 0) {
                            M0 = ve6.M0(2131750688, null);
                        }
                        M0 = "";
                    }
                } else if ((i3 & 1) != 0) {
                    if ((i3 & (-2)) == 0) {
                        M0 = ve6.M0(2131750748, null);
                    }
                    M0 = "";
                } else if ((i3 & 2) != 0) {
                    if ((i3 & (-3)) == 0) {
                        M0 = ve6.M0(2131750675, null);
                    }
                    M0 = "";
                } else if ((i3 & 4) != 0) {
                    if ((i3 & (-5)) == 0) {
                        M0 = ve6.M0(2131750731, null);
                    }
                    M0 = "";
                } else if ((i3 & 16) != 0) {
                    if ((i3 & (-17)) == 0) {
                        M0 = ve6.M0(2131750758, null);
                    }
                    M0 = "";
                } else {
                    if ((i3 & 8) != 0 && (i3 & (-9)) == 0) {
                        M0 = ve6.M0(2131750757, null);
                    }
                    M0 = "";
                }
                if (M0.length() <= 12) {
                    str = M0;
                }
                this.x = str;
                ah4 ah4Var = this.J;
                if (ah4Var != null) {
                    ah4Var.e(gm.cloneSpans(str, -1, ah4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                }
                yc9 L = this.a.L(this.d);
                if (L != null) {
                    this.b.y(L);
                }
            }
        }
    }

    public final void n0() {
        gt2 gt2Var;
        fg7 messagesController = getMessagesController();
        lf7 lf7Var = this.r;
        messagesController.y5(lf7Var);
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        for (int i = 0; i < lf7Var.h.size(); i++) {
            long longValue = ((Long) lf7Var.h.get(i)).longValue();
            if (longValue < 0 && i0(getMessagesController().M0(Long.valueOf(-longValue)))) {
                arrayList.add(getMessagesController().j1(longValue));
            }
        }
        if (getUserConfig().p()) {
            gt2Var = getMessagesController().l4.l1;
        } else {
            gt2Var = getMessagesController().l4.k1;
        }
        if (arrayList.size() > gt2Var.f()) {
            showDialog(new p76(4, this.currentAccount, null, getParentActivity(), this));
        } else if (!arrayList.isEmpty()) {
            TL_chatlists.TL_chatlists_exportChatlistInvite tL_chatlists_exportChatlistInvite = new TL_chatlists.TL_chatlists_exportChatlistInvite();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tL_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = lf7Var.a;
            tL_chatlists_exportChatlistInvite.peers = arrayList;
            tL_chatlists_exportChatlistInvite.title = "";
            getConnectionsManager().sendRequest(tL_chatlists_exportChatlistInvite, new og4(this, (byte) 1));
        } else {
            ig4 ig4Var = new ig4(lf7Var, null);
            ig4Var.y = new mg4(this, (byte) 3);
            ig4Var.x = new mg4(this, (byte) 4);
            presentFragment(ig4Var);
        }
    }

    public final void o0() {
        if (this.w) {
            this.w = false;
            Paint.FontMetricsInt titleFontMetricsInt = this.simpleActionBar.getTitleFontMetricsInt();
            lf7 lf7Var = this.r;
            Spannable A5 = a87.A5(zw3.m(lf7Var.b, titleFontMetricsInt, false, null, 0), lf7Var.c, titleFontMetricsInt, false);
            kqa kqaVar = this.simpleActionBar;
            kqaVar.getClass();
            q53 q53Var = q53.h;
            if (!kqaVar.O()) {
                kqaVar.setTitle(A5);
                return;
            } else {
                kqaVar.c.e(A5, true, 220L, q53Var);
                return;
            }
        }
        finishFragment();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        uu3 uu3Var;
        hh4 hh4Var = this.L;
        if (hh4Var != null && (uu3Var = hh4Var.b) != null && uu3Var.e) {
            if (z) {
                uu3Var.m(true);
                return false;
            }
            return false;
        }
        return j0(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        B0();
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
        hh4 hh4Var;
        View view = this.fragmentView;
        if (view != null && (hh4Var = this.L) != null && hh4Var.b.e) {
            view.requestLayout();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        B0();
        a84 a84Var = this.U;
        if (a84Var != null) {
            a84Var.run();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        uu3 uu3Var;
        int themedColor;
        try {
            super.onThemeColorsChanged();
            C0();
            try {
                hh4 hh4Var = this.L;
                if (hh4Var != null && (uu3Var = hh4Var.b) != null && uu3Var.getEditText() != null && (themedColor = getThemedColor(ctb.Fi)) != this.V) {
                    this.V = themedColor;
                    this.L.b.getEditText().setEmojiColor(Integer.valueOf(themedColor));
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
        } catch (Exception e2) {
            ae4.g(e2, true);
        }
    }

    public final void p0() {
        int i;
        int i2;
        this.y = !this.y;
        bh4 bh4Var = this.K;
        if (bh4Var != null) {
            ri riVar = bh4Var.r;
            String str = null;
            if (m0(this.x)) {
                if (this.y) {
                    i2 = 2131750692;
                } else {
                    i2 = 2131750691;
                }
                str = ve6.M0(i2, null);
            }
            riVar.setText(str);
        }
        vl.r(this.currentAccount, this.y);
        k0(true);
        kqa kqaVar = this.simpleActionBar;
        if (kqaVar != null) {
            int i3 = 26;
            if (kqaVar.getTitleTextView() != null) {
                dra titleTextView = this.simpleActionBar.getTitleTextView();
                if (this.y) {
                    i = 0;
                } else {
                    i = 26;
                }
                titleTextView.setEmojiCacheType(i);
            }
            if (this.simpleActionBar.getTitleTextView2() != null) {
                dra titleTextView2 = this.simpleActionBar.getTitleTextView2();
                if (this.y) {
                    i3 = 0;
                }
                titleTextView2.setEmojiCacheType(i3);
            }
        }
    }

    public final void q0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
                    lf7 lf7Var = this.r;
                    int i2 = lf7Var.g;
                    int i3 = fg7.s5;
                    lf7Var.g = i2 & (-513);
                }
                B0();
            }
        }
    }

    public final void r0(TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        B0();
    }

    public final void s0(int i, boolean z) {
        lf7 lf7Var;
        if (!this.T && (lf7Var = this.r) != null && lf7Var.c() && lf7Var.e()) {
            this.T = true;
            this.U = new a84(this, z, i, (byte) 1);
            if (getLayoutContainer() != null) {
                this.U.run();
                this.U = null;
            }
        }
    }

    public final void t0(ArrayList arrayList, ArrayList arrayList2, boolean z) {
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
                s0(size, true);
            } else if (i > 0) {
                s0(i, false);
            }
        } else if (size > 0) {
            s0(size, false);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        lj5 lj5Var = this.S;
        if (lj5Var != null) {
            lj5Var.f(true);
            this.S = null;
        }
        x0(new ng4(this, (byte) 0), true);
    }

    public final void x0(Runnable runnable, boolean z) {
        CharSequence[] charSequenceArr = {this.x};
        y0(this.r, this.E, charSequenceArr[0].toString(), getMediaDataController().Y(charSequenceArr, false, true), true ^ this.y, this.F, this.G, this.H, this.I, this.s, false, this.h, true, z, this, new i14(this, runnable, (byte) 26));
    }

    public final void z0(boolean z) {
        ArrayList arrayList;
        if (z) {
            arrayList = this.G;
        } else {
            arrayList = this.H;
        }
        UsersSelectActivity usersSelectActivity = new UsersSelectActivity(this.E, arrayList, z);
        usersSelectActivity.G = this.r.c();
        usersSelectActivity.n = new f51((byte) 6, this, z);
        presentFragment(usersSelectActivity);
    }
}
