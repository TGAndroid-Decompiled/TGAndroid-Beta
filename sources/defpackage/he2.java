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
public final class he2 extends e implements gr7 {
    public v69 E;
    public final ArrayList F;
    public TLRPC.Chat a;
    public TLRPC.ChatFull b;
    public final long c;
    public ArrayList d;
    public FrameLayout e;
    public qb9 f;
    public ge2 h;
    public final ArrayList n;
    public LinearLayout r;
    public int s;
    public byte w;
    public v69 x;
    public v69 y;

    public he2(Bundle bundle) {
        super(bundle);
        this.d = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.F = new ArrayList();
        this.c = bundle.getLong("chat_id", 0L);
    }

    public final void Z(int i, boolean z) {
        if (this.s != i) {
            this.s = i;
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.F;
                boolean z2 = true;
                if (i2 >= arrayList.size()) {
                    break;
                }
                v69 v69Var = (v69) arrayList.get(i2);
                if (i != i2) {
                    z2 = false;
                }
                v69Var.a(z2, z);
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
                ge2 ge2Var = this.h;
                if (ge2Var != null && z) {
                    ge2Var.p(2, arrayList2.size() + 1);
                }
            } else if (!this.d.isEmpty()) {
                this.d.clear();
                ge2 ge2Var2 = this.h;
                if (ge2Var2 != null && z) {
                    ge2Var2.q(2, arrayList2.size() + 1);
                }
            }
            ge2 ge2Var3 = this.h;
            if (ge2Var3 != null && z) {
                ge2Var3.g(1);
            }
            ge2 ge2Var4 = this.h;
            if (ge2Var4 != null && !z) {
                ge2Var4.f();
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(ue6.M0(2131746106, null));
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 26));
        FrameLayout frameLayout = new FrameLayout(context);
        this.n.addAll(getMediaDataController().n);
        li5 li5Var = new li5(context);
        li5Var.setText(ue6.M0(2131753744, null));
        LinearLayout linearLayout = new LinearLayout(context);
        this.r = linearLayout;
        linearLayout.setOrientation(1);
        this.r.setClickable(true);
        v69 v69Var = new v69(context, null);
        this.x = v69Var;
        v69Var.c(ue6.M0(2131754276, null), false, true);
        v69 v69Var2 = new v69(context, null);
        this.y = v69Var2;
        v69Var2.c(ue6.M0(2131745012, null), false, true);
        v69 v69Var3 = new v69(context, null);
        this.E = v69Var3;
        v69Var3.c(ue6.M0(2131747898, null), false, false);
        this.r.addView(li5Var, rxe.o(-1, -2));
        this.r.addView(this.x, rxe.o(-1, -2));
        this.r.addView(this.y, rxe.o(-1, -2));
        this.r.addView(this.E, rxe.o(-1, -2));
        ArrayList arrayList = this.F;
        arrayList.clear();
        arrayList.add(this.x);
        arrayList.add(this.y);
        arrayList.add(this.E);
        this.x.setOnClickListener(new View.OnClickListener(this) {
            public final he2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final he2 he2Var = this.b;
                switch (b) {
                    case 0:
                        gl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                he2 he2Var2 = he2Var;
                                switch (b2) {
                                    case 0:
                                        he2Var2.Z(2, true);
                                        return;
                                    case 1:
                                        he2Var2.Z(1, true);
                                        return;
                                    default:
                                        he2Var2.Z(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        gl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                he2 he2Var2 = he2Var;
                                switch (b2) {
                                    case 0:
                                        he2Var2.Z(2, true);
                                        return;
                                    case 1:
                                        he2Var2.Z(1, true);
                                        return;
                                    default:
                                        he2Var2.Z(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        gl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                he2 he2Var2 = he2Var;
                                switch (b2) {
                                    case 0:
                                        he2Var2.Z(2, true);
                                        return;
                                    case 1:
                                        he2Var2.Z(1, true);
                                        return;
                                    default:
                                        he2Var2.Z(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.y.setOnClickListener(new View.OnClickListener(this) {
            public final he2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final he2 he2Var = this.b;
                switch (b) {
                    case 0:
                        gl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                he2 he2Var2 = he2Var;
                                switch (b2) {
                                    case 0:
                                        he2Var2.Z(2, true);
                                        return;
                                    case 1:
                                        he2Var2.Z(1, true);
                                        return;
                                    default:
                                        he2Var2.Z(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        gl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                he2 he2Var2 = he2Var;
                                switch (b2) {
                                    case 0:
                                        he2Var2.Z(2, true);
                                        return;
                                    case 1:
                                        he2Var2.Z(1, true);
                                        return;
                                    default:
                                        he2Var2.Z(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        gl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                he2 he2Var2 = he2Var;
                                switch (b2) {
                                    case 0:
                                        he2Var2.Z(2, true);
                                        return;
                                    case 1:
                                        he2Var2.Z(1, true);
                                        return;
                                    default:
                                        he2Var2.Z(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        this.E.setOnClickListener(new View.OnClickListener(this) {
            public final he2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                final he2 he2Var = this.b;
                switch (b) {
                    case 0:
                        gl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                he2 he2Var2 = he2Var;
                                switch (b2) {
                                    case 0:
                                        he2Var2.Z(2, true);
                                        return;
                                    case 1:
                                        he2Var2.Z(1, true);
                                        return;
                                    default:
                                        he2Var2.Z(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    case 1:
                        gl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                he2 he2Var2 = he2Var;
                                switch (b2) {
                                    case 0:
                                        he2Var2.Z(2, true);
                                        return;
                                    case 1:
                                        he2Var2.Z(1, true);
                                        return;
                                    default:
                                        he2Var2.Z(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        gl.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r2;
                                he2 he2Var2 = he2Var;
                                switch (b2) {
                                    case 0:
                                        he2Var2.Z(2, true);
                                        return;
                                    case 1:
                                        he2Var2.Z(1, true);
                                        return;
                                    default:
                                        he2Var2.Z(0, true);
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        v69 v69Var4 = this.x;
        int i = zsb.d6;
        int w0 = zsb.w0(null, i, false);
        int i2 = zsb.i6;
        xtb.R(v69Var4, zsb.g0(w0, zsb.w0(null, i2, false)), xtb.M(i), xtb.M(i2), null);
        xtb.R(this.y, zsb.g0(zsb.w0(null, i, false), zsb.w0(null, i2, false)), xtb.M(i), xtb.M(i2), null);
        xtb.R(this.E, zsb.g0(zsb.w0(null, i, false), zsb.w0(null, i2, false)), xtb.M(i), xtb.M(i2), null);
        Z(this.w, false);
        qb9 qb9Var = new qb9(context, null);
        this.f = qb9Var;
        qb9Var.setLayoutManager(new a86());
        qb9 qb9Var2 = this.f;
        ge2 ge2Var = new ge2(this, context);
        this.h = ge2Var;
        qb9Var2.setAdapter(ge2Var);
        this.f.setOnItemClickListener(new u(this, (byte) 11));
        frameLayout.addView(this.f, rxe.g());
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
            if (i == kr7.Y4) {
                ArrayList arrayList = this.n;
                arrayList.clear();
                arrayList.addAll(getMediaDataController().n);
                this.h.f();
            } else if (i == kr7.y1 && ((Long) objArr[0]).longValue() == (-this.c)) {
                wn5 wn5Var = this.parentLayout;
                if (wn5Var != null && wn5Var.getLastFragment() == this) {
                    finishFragment();
                } else {
                    removeSelfFromStack();
                }
            }
        }
    }

    @Override
    public final qb9 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return s4f.a(new e10(this, (byte) 4), zsb.d6, zsb.G6, zsb.z6, zsb.i6, zsb.a7, zsb.B6, zsb.p7, zsb.f6, zsb.g6, zsb.O6, zsb.P6, zsb.Q6, zsb.R6);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        fg7 messagesController = getMessagesController();
        long j = this.c;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.a = M0;
        if (M0 == null) {
            TLRPC.Chat Q = ui7.a0(this.currentAccount).Q(j);
            this.a = Q;
            if (Q != null) {
                getMessagesController().a4(this.a, true);
                if (this.b == null) {
                    TLRPC.ChatFull F0 = ui7.a0(this.currentAccount).F0(this.c, ae2.T(this.a), new CountDownLatch(1), false, false, 0);
                    this.b = F0;
                    if (F0 == null) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        getNotificationCenter().b(this, kr7.Y4);
        getNotificationCenter().b(this, kr7.y1);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        fg7 messagesController = getMessagesController();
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
        messagesController.getConnectionsManager().sendRequest(tL_messages_setChatAvailableReactions, new zb7(messagesController, j, tL_messages_setChatAvailableReactions, (byte) 5));
        getNotificationCenter().n(this, kr7.Y4);
        getNotificationCenter().n(this, kr7.y1);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
