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
public final class ke2 extends e implements kp7 {
    public x49 E;
    public final ArrayList F;
    public TLRPC.Chat a;
    public TLRPC.ChatFull b;
    public final long c;
    public ArrayList d;
    public FrameLayout e;
    public u99 f;
    public je2 h;
    public final ArrayList n;
    public LinearLayout r;
    public int s;
    public byte w;
    public x49 x;
    public x49 y;

    public ke2(Bundle bundle) {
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
                x49 x49Var = (x49) arrayList.get(i2);
                if (i != i2) {
                    z2 = false;
                }
                x49Var.a(z2, z);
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
                je2 je2Var = this.h;
                if (je2Var != null && z) {
                    je2Var.p(2, arrayList2.size() + 1);
                }
            } else if (!this.d.isEmpty()) {
                this.d.clear();
                je2 je2Var2 = this.h;
                if (je2Var2 != null && z) {
                    je2Var2.q(2, arrayList2.size() + 1);
                }
            }
            je2 je2Var3 = this.h;
            if (je2Var3 != null && z) {
                je2Var3.g(1);
            }
            je2 je2Var4 = this.h;
            if (je2Var4 != null && !z) {
                je2Var4.f();
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(nd6.M0(2131746082, null));
        this.simpleActionBar.setBackButtonImage(2131231244);
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 27));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n.addAll(getMediaDataController().n);
        fh5 fh5Var = new fh5(context);
        fh5Var.setText(nd6.M0(2131753720, null));
        LinearLayout linearLayout = new LinearLayout(context);
        this.r = linearLayout;
        linearLayout.setOrientation(1);
        this.r.setClickable(true);
        x49 x49Var = new x49(context, null);
        this.x = x49Var;
        x49Var.c(nd6.M0(2131754252, null), false, true);
        x49 x49Var2 = new x49(context, null);
        this.y = x49Var2;
        x49Var2.c(nd6.M0(2131744988, null), false, true);
        x49 x49Var3 = new x49(context, null);
        this.E = x49Var3;
        x49Var3.c(nd6.M0(2131747874, null), false, false);
        this.r.addView(fh5Var, dve.o(-1, -2));
        this.r.addView(this.x, dve.o(-1, -2));
        this.r.addView(this.y, dve.o(-1, -2));
        this.r.addView(this.E, dve.o(-1, -2));
        ArrayList arrayList = this.F;
        arrayList.clear();
        arrayList.add(this.x);
        arrayList.add(this.y);
        arrayList.add(this.E);
        this.x.setOnClickListener(new View.OnClickListener(this) {
            public final ke2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final ke2 ke2Var = this.b;
                switch (b) {
                    case 0:
                        hm.c3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ke2 ke2Var2 = ke2Var;
                                switch (b2) {
                                    case 0:
                                        ke2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ke2Var2.a0(1, true);
                                        return;
                                    default:
                                        ke2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        hm.c3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ke2 ke2Var2 = ke2Var;
                                switch (b2) {
                                    case 0:
                                        ke2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ke2Var2.a0(1, true);
                                        return;
                                    default:
                                        ke2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        hm.c3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ke2 ke2Var2 = ke2Var;
                                switch (b2) {
                                    case 0:
                                        ke2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ke2Var2.a0(1, true);
                                        return;
                                    default:
                                        ke2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final ke2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final ke2 ke2Var = this.b;
                switch (b) {
                    case 0:
                        hm.c3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ke2 ke2Var2 = ke2Var;
                                switch (b2) {
                                    case 0:
                                        ke2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ke2Var2.a0(1, true);
                                        return;
                                    default:
                                        ke2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        hm.c3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ke2 ke2Var2 = ke2Var;
                                switch (b2) {
                                    case 0:
                                        ke2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ke2Var2.a0(1, true);
                                        return;
                                    default:
                                        ke2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        hm.c3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ke2 ke2Var2 = ke2Var;
                                switch (b2) {
                                    case 0:
                                        ke2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ke2Var2.a0(1, true);
                                        return;
                                    default:
                                        ke2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.E.setOnClickListener(new View.OnClickListener(this) {
            public final ke2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final ke2 ke2Var = this.b;
                switch (b) {
                    case 0:
                        hm.c3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ke2 ke2Var2 = ke2Var;
                                switch (b2) {
                                    case 0:
                                        ke2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ke2Var2.a0(1, true);
                                        return;
                                    default:
                                        ke2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        hm.c3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ke2 ke2Var2 = ke2Var;
                                switch (b2) {
                                    case 0:
                                        ke2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ke2Var2.a0(1, true);
                                        return;
                                    default:
                                        ke2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        hm.c3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                ke2 ke2Var2 = ke2Var;
                                switch (b2) {
                                    case 0:
                                        ke2Var2.a0(2, true);
                                        return;
                                    case 1:
                                        ke2Var2.a0(1, true);
                                        return;
                                    default:
                                        ke2Var2.a0(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        x49 x49Var4 = this.x;
        int i = brb.d6;
        int w0 = brb.w0(null, i, false);
        int i2 = brb.i6;
        asb.R(x49Var4, brb.g0(w0, brb.w0(null, i2, false)), asb.M(i), asb.M(i2), null);
        asb.R(this.y, brb.g0(brb.w0(null, i, false), brb.w0(null, i2, false)), asb.M(i), asb.M(i2), null);
        asb.R(this.E, brb.g0(brb.w0(null, i, false), brb.w0(null, i2, false)), asb.M(i), asb.M(i2), null);
        a0(this.w, false);
        u99 u99Var = new u99(context, null);
        this.f = u99Var;
        u99Var.setLayoutManager(new v66());
        u99 u99Var2 = this.f;
        je2 je2Var = new je2(this, context);
        this.h = je2Var;
        u99Var2.setAdapter(je2Var);
        this.f.setOnItemClickListener(new u(this, (byte) 12));
        frameLayout.addView(this.f, dve.g());
        this.f.t1();
        this.f.setSectionsDrawBackground(true);
        this.e = frameLayout;
        this.fragmentView = frameLayout;
        this.h.f();
        return this.e;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == op7.Y4) {
                ArrayList arrayList = this.n;
                arrayList.clear();
                arrayList.addAll(getMediaDataController().n);
                this.h.f();
            } else if (i == op7.y1 && ((Long) objArr[0]).longValue() == (-this.c)) {
                qm5 qm5Var = this.parentLayout;
                if (qm5Var != null && qm5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return j2f.a(new t10(this, (byte) 4), brb.d6, brb.G6, brb.z6, brb.i6, brb.a7, brb.B6, brb.p7, brb.f6, brb.g6, brb.O6, brb.P6, brb.Q6, brb.R6);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        ye7 messagesController = getMessagesController();
        long j = this.c;
        TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
        this.a = N0;
        if (N0 == null) {
            TLRPC.Chat Q = nh7.a0(this.currentAccount).Q(j);
            this.a = Q;
            if (Q != null) {
                getMessagesController().b4(this.a, true);
                if (this.b == null) {
                    TLRPC.ChatFull F0 = nh7.a0(this.currentAccount).F0(this.c, de2.T(this.a), new CountDownLatch(1), false, false, 0);
                    this.b = F0;
                    if (F0 == null) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        getNotificationCenter().b(this, op7.Y4);
        getNotificationCenter().b(this, op7.y1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ye7 messagesController = getMessagesController();
        int i = this.s;
        ArrayList arrayList = this.d;
        messagesController.getClass();
        TLRPC.TL_messages_setChatAvailableReactions tL_messages_setChatAvailableReactions = new TLRPC.TL_messages_setChatAvailableReactions();
        long j = this.c;
        tL_messages_setChatAvailableReactions.peer = messagesController.k1(-j);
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
        messagesController.getConnectionsManager().sendRequest(tL_messages_setChatAvailableReactions, new ta7(messagesController, j, tL_messages_setChatAvailableReactions, (byte) 5));
        getNotificationCenter().n(this, op7.Y4);
        getNotificationCenter().n(this, op7.y1);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
