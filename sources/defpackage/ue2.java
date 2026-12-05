package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ue2 extends e implements nt7 {
    public b99 E;
    public final ArrayList F;
    public TLRPC.Chat a;
    public TLRPC.ChatFull b;
    public final long c;
    public ArrayList d;
    public FrameLayout e;
    public td9 f;
    public te2 h;
    public final ArrayList n;
    public LinearLayout r;
    public int s;
    public byte w;
    public b99 x;
    public b99 y;

    public ue2(Bundle bundle) {
        super(bundle);
        this.d = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.F = new ArrayList();
        this.c = bundle.getLong("chat_id", 0L);
    }

    public final void a0(int i, boolean z) {
        if (this.s != i) {
            this.s = i;
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.F;
                boolean z2 = true;
                if (i2 >= arrayList.size()) {
                    break;
                }
                b99 b99Var = (b99) arrayList.get(i2);
                if (i != i2) {
                    z2 = false;
                }
                b99Var.a(z2, z);
                i2++;
            }
            ArrayList arrayList2 = this.n;
            if (i == 1) {
                if (z) {
                    this.d.clear();
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals("👍") || tL_availableReaction.reaction.equals("👎")) {
                            this.d.add(tL_availableReaction.reaction);
                        }
                    }
                    if (this.d.isEmpty() && arrayList2.size() >= 2) {
                        this.d.add(((TLRPC.TL_availableReaction) arrayList2.get(0)).reaction);
                        this.d.add(((TLRPC.TL_availableReaction) arrayList2.get(1)).reaction);
                    }
                }
                te2 te2Var = this.h;
                if (te2Var != null && z) {
                    te2Var.p(2, arrayList2.size() + 1);
                }
            } else if (!this.d.isEmpty()) {
                this.d.clear();
                te2 te2Var2 = this.h;
                if (te2Var2 != null && z) {
                    te2Var2.q(2, arrayList2.size() + 1);
                }
            }
            te2 te2Var3 = this.h;
            if (te2Var3 != null && z) {
                te2Var3.g(1);
            }
            te2 te2Var4 = this.h;
            if (te2Var4 != null && !z) {
                te2Var4.f();
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(ag6.M0(2131746061, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 26));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n.addAll(getMediaDataController().n);
        pj5 pj5Var = new pj5(context);
        pj5Var.setText(ag6.M0(2131753744, null));
        LinearLayout linearLayout = new LinearLayout(context);
        this.r = linearLayout;
        linearLayout.setOrientation(1);
        this.r.setClickable(true);
        b99 b99Var = new b99(context, null);
        this.x = b99Var;
        b99Var.c(ag6.M0(2131754276, null), false, true);
        b99 b99Var2 = new b99(context, null);
        this.y = b99Var2;
        b99Var2.c(ag6.M0(2131744964, null), false, true);
        b99 b99Var3 = new b99(context, null);
        this.E = b99Var3;
        b99Var3.c(ag6.M0(2131747853, null), false, false);
        this.r.addView(pj5Var, j0f.o(-1, -2));
        this.r.addView(this.x, j0f.o(-1, -2));
        this.r.addView(this.y, j0f.o(-1, -2));
        this.r.addView(this.E, j0f.o(-1, -2));
        ArrayList arrayList = this.F;
        arrayList.clear();
        arrayList.add(this.x);
        arrayList.add(this.y);
        arrayList.add(this.E);
        this.x.setOnClickListener(new View.OnClickListener(this) {
            public final ue2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final ue2 ue2Var = this.b;
                switch (b) {
                    case 0:
                        pl.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ue2 ue2Var2 = ue2Var;
                                switch (b2) {
                                    case 0:
                                        ue2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ue2Var2.a0(1, true);
                                        return;
                                    default:
                                        ue2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        pl.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ue2 ue2Var2 = ue2Var;
                                switch (b2) {
                                    case 0:
                                        ue2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ue2Var2.a0(1, true);
                                        return;
                                    default:
                                        ue2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        pl.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ue2 ue2Var2 = ue2Var;
                                switch (b2) {
                                    case 0:
                                        ue2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ue2Var2.a0(1, true);
                                        return;
                                    default:
                                        ue2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final ue2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final ue2 ue2Var = this.b;
                switch (b) {
                    case 0:
                        pl.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ue2 ue2Var2 = ue2Var;
                                switch (b2) {
                                    case 0:
                                        ue2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ue2Var2.a0(1, true);
                                        return;
                                    default:
                                        ue2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        pl.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ue2 ue2Var2 = ue2Var;
                                switch (b2) {
                                    case 0:
                                        ue2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ue2Var2.a0(1, true);
                                        return;
                                    default:
                                        ue2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        pl.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ue2 ue2Var2 = ue2Var;
                                switch (b2) {
                                    case 0:
                                        ue2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ue2Var2.a0(1, true);
                                        return;
                                    default:
                                        ue2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.E.setOnClickListener(new View.OnClickListener(this) {
            public final ue2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final ue2 ue2Var = this.b;
                switch (b) {
                    case 0:
                        pl.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ue2 ue2Var2 = ue2Var;
                                switch (b2) {
                                    case 0:
                                        ue2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ue2Var2.a0(1, true);
                                        return;
                                    default:
                                        ue2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        pl.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ue2 ue2Var2 = ue2Var;
                                switch (b2) {
                                    case 0:
                                        ue2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ue2Var2.a0(1, true);
                                        return;
                                    default:
                                        ue2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        pl.e3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ue2 ue2Var2 = ue2Var;
                                switch (b2) {
                                    case 0:
                                        ue2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ue2Var2.a0(1, true);
                                        return;
                                    default:
                                        ue2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        b99 b99Var4 = this.x;
        int i = lvb.d6;
        int w0 = lvb.w0(null, i, false);
        int i2 = lvb.i6;
        jwb.R(b99Var4, lvb.g0(w0, lvb.w0(null, i2, false)), jwb.M(i), jwb.M(i2), null);
        jwb.R(this.y, lvb.g0(lvb.w0(null, i, false), lvb.w0(null, i2, false)), jwb.M(i), jwb.M(i2), null);
        jwb.R(this.E, lvb.g0(lvb.w0(null, i, false), lvb.w0(null, i2, false)), jwb.M(i), jwb.M(i2), null);
        a0(this.w, false);
        td9 td9Var = new td9(context, null);
        this.f = td9Var;
        td9Var.setLayoutManager(new g96());
        td9 td9Var2 = this.f;
        te2 te2Var = new te2(this, context);
        this.h = te2Var;
        td9Var2.setAdapter(te2Var);
        this.f.setOnItemClickListener(new u(this, (byte) 11));
        frameLayout.addView(this.f, j0f.g());
        this.f.x1();
        this.f.setSectionsDrawBackground(true);
        this.e = frameLayout;
        this.fragmentView = frameLayout;
        this.h.f();
        return this.e;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == rt7.a5) {
                ArrayList arrayList = this.n;
                arrayList.clear();
                arrayList.addAll(getMediaDataController().n);
                this.h.f();
            } else if (i == rt7.A1 && ((Long) objArr[0]).longValue() == (-this.c)) {
                zo5 zo5Var = this.parentLayout;
                if (zo5Var != null && zo5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return m7f.a(new s10(this, (byte) 4), lvb.d6, lvb.G6, lvb.z6, lvb.i6, lvb.a7, lvb.B6, lvb.p7, lvb.f6, lvb.g6, lvb.O6, lvb.P6, lvb.Q6, lvb.R6);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        kh7 messagesController = getMessagesController();
        long j = this.c;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.a = M0;
        if (M0 == null) {
            TLRPC.Chat Q = ak7.a0(this.currentAccount).Q(j);
            this.a = Q;
            if (Q != null) {
                getMessagesController().b4(this.a, true);
                if (this.b == null) {
                    TLRPC.ChatFull F0 = ak7.a0(this.currentAccount).F0(this.c, ne2.T(this.a), new CountDownLatch(1), false, false, 0);
                    this.b = F0;
                    if (F0 == null) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        getNotificationCenter().b(this, rt7.a5);
        getNotificationCenter().b(this, rt7.A1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        kh7 messagesController = getMessagesController();
        int i = this.s;
        ArrayList arrayList = this.d;
        messagesController.getClass();
        TLRPC.TL_messages_setChatAvailableReactions tL_messages_setChatAvailableReactions = new TLRPC.TL_messages_setChatAvailableReactions();
        long j = this.c;
        tL_messages_setChatAvailableReactions.peer = messagesController.j1(-j);
        if (i == 2) {
            tL_messages_setChatAvailableReactions.available_reactions = new TLRPC.TL_chatReactionsNone();
        } else if (i == 0) {
            tL_messages_setChatAvailableReactions.available_reactions = new TLRPC.TL_chatReactionsAll();
        } else {
            TLRPC.TL_chatReactionsSome tL_chatReactionsSome = new TLRPC.TL_chatReactionsSome();
            tL_messages_setChatAvailableReactions.available_reactions = tL_chatReactionsSome;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                tL_reactionEmoji.emoticon = (String) arrayList.get(i2);
                tL_chatReactionsSome.reactions.add(tL_reactionEmoji);
            }
        }
        messagesController.getConnectionsManager().sendRequest(tL_messages_setChatAvailableReactions, new gd7(messagesController, j, tL_messages_setChatAvailableReactions, (byte) 5));
        getNotificationCenter().n(this, rt7.a5);
        getNotificationCenter().n(this, rt7.A1);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
