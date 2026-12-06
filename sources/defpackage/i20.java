package defpackage;

import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class i20 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final KeyEvent.Callback e;
    public final Object f;
    public final Object g;
    public final Object h;

    public i20(l30 l30Var, boolean z, k97 k97Var, boolean z2, Runnable runnable, long j, TLRPC.Document document) {
        this.e = l30Var;
        this.b = z;
        this.f = k97Var;
        this.c = z2;
        this.g = runnable;
        this.d = j;
        this.h = document;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                final l30 l30Var = (l30) callback;
                k97 k97Var = (k97) obj3;
                final Runnable runnable = (Runnable) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                final boolean z = this.c;
                if (tL_error != null) {
                    if (eg4.r(tL_error.text)) {
                        if (!this.b && k97Var.f1() >= 0) {
                            if (k97.B0(k97Var.k) >= 0) {
                                final int f1 = k97Var.f1();
                                TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                                tL_messages_getMessages.id.add(Integer.valueOf(f1));
                                ConnectionsManager.getInstance(l30Var.a).sendRequest(tL_messages_getMessages, new RequestDelegate() {
                                    @Override
                                    public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                        byte b2 = r5;
                                        TLRPC.Message message = null;
                                        Runnable runnable2 = runnable;
                                        boolean z2 = z;
                                        int i = f1;
                                        final l30 l30Var2 = l30Var;
                                        switch (b2) {
                                            case 0:
                                                if (tLObject2 instanceof TLRPC.messages_Messages) {
                                                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                                                    int i2 = 0;
                                                    while (true) {
                                                        if (i2 < messages_messages.messages.size()) {
                                                            if (messages_messages.messages.get(i2).id == i) {
                                                                message = messages_messages.messages.get(i2);
                                                            } else {
                                                                i2++;
                                                            }
                                                        }
                                                    }
                                                    if (message != null) {
                                                        l30Var2.G0(new k97(l30Var2.a, message, false, true), z2, runnable2, true);
                                                        return;
                                                    } else {
                                                        ul.e3(new Runnable() {
                                                            @Override
                                                            public final void run() {
                                                                byte b3 = r2;
                                                                l30 l30Var3 = l30Var2;
                                                                switch (b3) {
                                                                    case 0:
                                                                        new h41((FrameLayout) l30Var3.b, l30Var3.H0).t(fg6.a0(null, null, 2131743475, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                    default:
                                                                        new h41((FrameLayout) l30Var3.b, l30Var3.H0).t(fg6.a0(null, null, 2131743475, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                } else if (tL_error2 != null) {
                                                    ul.e3(new j20(l30Var2, tL_error2, (byte) 3));
                                                    return;
                                                } else {
                                                    return;
                                                }
                                            default:
                                                if (tLObject2 instanceof TLRPC.messages_Messages) {
                                                    TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                                                    int i3 = 0;
                                                    while (true) {
                                                        if (i3 < messages_messages2.messages.size()) {
                                                            if (messages_messages2.messages.get(i3).id == i) {
                                                                message = messages_messages2.messages.get(i3);
                                                            } else {
                                                                i3++;
                                                            }
                                                        }
                                                    }
                                                    if (message != null) {
                                                        l30Var2.G0(new k97(l30Var2.a, message, false, true), z2, runnable2, true);
                                                        return;
                                                    } else {
                                                        ul.e3(new Runnable() {
                                                            @Override
                                                            public final void run() {
                                                                byte b3 = r2;
                                                                l30 l30Var3 = l30Var2;
                                                                switch (b3) {
                                                                    case 0:
                                                                        new h41((FrameLayout) l30Var3.b, l30Var3.H0).t(fg6.a0(null, null, 2131743475, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                    default:
                                                                        new h41((FrameLayout) l30Var3.b, l30Var3.H0).t(fg6.a0(null, null, 2131743475, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                } else if (tL_error2 != null) {
                                                    ul.e3(new j20(l30Var2, tL_error2, (byte) 2));
                                                    return;
                                                } else {
                                                    return;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                            final int f12 = k97Var.f1();
                            TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
                            tL_channels_getMessages.channel = qh7.s1(l30Var.a).h1(-k97.B0(k97Var.k));
                            tL_channels_getMessages.id.add(Integer.valueOf(f12));
                            ConnectionsManager.getInstance(l30Var.a).sendRequest(tL_channels_getMessages, new RequestDelegate() {
                                @Override
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                    byte b2 = r5;
                                    TLRPC.Message message = null;
                                    Runnable runnable2 = runnable;
                                    boolean z2 = z;
                                    int i = f12;
                                    final l30 l30Var2 = l30Var;
                                    switch (b2) {
                                        case 0:
                                            if (tLObject2 instanceof TLRPC.messages_Messages) {
                                                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                                                int i2 = 0;
                                                while (true) {
                                                    if (i2 < messages_messages.messages.size()) {
                                                        if (messages_messages.messages.get(i2).id == i) {
                                                            message = messages_messages.messages.get(i2);
                                                        } else {
                                                            i2++;
                                                        }
                                                    }
                                                }
                                                if (message != null) {
                                                    l30Var2.G0(new k97(l30Var2.a, message, false, true), z2, runnable2, true);
                                                    return;
                                                } else {
                                                    ul.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b3 = r2;
                                                            l30 l30Var3 = l30Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    new h41((FrameLayout) l30Var3.b, l30Var3.H0).t(fg6.a0(null, null, 2131743475, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                                default:
                                                                    new h41((FrameLayout) l30Var3.b, l30Var3.H0).t(fg6.a0(null, null, 2131743475, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            } else if (tL_error2 != null) {
                                                ul.e3(new j20(l30Var2, tL_error2, (byte) 3));
                                                return;
                                            } else {
                                                return;
                                            }
                                        default:
                                            if (tLObject2 instanceof TLRPC.messages_Messages) {
                                                TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                                                int i3 = 0;
                                                while (true) {
                                                    if (i3 < messages_messages2.messages.size()) {
                                                        if (messages_messages2.messages.get(i3).id == i) {
                                                            message = messages_messages2.messages.get(i3);
                                                        } else {
                                                            i3++;
                                                        }
                                                    }
                                                }
                                                if (message != null) {
                                                    l30Var2.G0(new k97(l30Var2.a, message, false, true), z2, runnable2, true);
                                                    return;
                                                } else {
                                                    ul.e3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b3 = r2;
                                                            l30 l30Var3 = l30Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    new h41((FrameLayout) l30Var3.b, l30Var3.H0).t(fg6.a0(null, null, 2131743475, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                                default:
                                                                    new h41((FrameLayout) l30Var3.b, l30Var3.H0).t(fg6.a0(null, null, 2131743475, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            } else if (tL_error2 != null) {
                                                ul.e3(new j20(l30Var2, tL_error2, (byte) 2));
                                                return;
                                            } else {
                                                return;
                                            }
                                    }
                                }
                            });
                            return;
                        }
                        ul.e3(new j20(l30Var, tL_error, (byte) 0));
                        return;
                    }
                    ul.e3(new j20(l30Var, tL_error, (byte) 1));
                }
                ul.e3(new mg2(l30Var, this.d, z, document, runnable));
                return;
            default:
                final iq8 iq8Var = (iq8) callback;
                final qh7 qh7Var = (qh7) obj3;
                final TLRPC.TL_channels_searchPosts tL_channels_searchPosts = (TLRPC.TL_channels_searchPosts) obj2;
                final ConnectionsManager connectionsManager = (ConnectionsManager) obj;
                final boolean z2 = this.b;
                final boolean z3 = this.c;
                final long j = this.d;
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq8.run():void");
                    }
                });
                return;
        }
    }

    public i20(iq8 iq8Var, qh7 qh7Var, boolean z, TLRPC.TL_channels_searchPosts tL_channels_searchPosts, boolean z2, long j, ConnectionsManager connectionsManager) {
        this.e = iq8Var;
        this.f = qh7Var;
        this.b = z;
        this.g = tL_channels_searchPosts;
        this.c = z2;
        this.d = j;
        this.h = connectionsManager;
    }
}
