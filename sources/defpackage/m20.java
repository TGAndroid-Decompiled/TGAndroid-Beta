package defpackage;

import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class m20 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final KeyEvent.Callback e;
    public final Object f;
    public final Object g;
    public final Object h;

    public m20(p30 p30Var, boolean z, ca7 ca7Var, boolean z2, Runnable runnable, long j, TLRPC.Document document) {
        this.e = p30Var;
        this.b = z;
        this.f = ca7Var;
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
                final p30 p30Var = (p30) callback;
                ca7 ca7Var = (ca7) obj3;
                final Runnable runnable = (Runnable) obj2;
                TLRPC.Document document = (TLRPC.Document) obj;
                final boolean z = this.c;
                if (tL_error != null) {
                    if (hg4.r(tL_error.text)) {
                        if (!this.b && ca7Var.f1() >= 0) {
                            if (ca7.B0(ca7Var.k) >= 0) {
                                final int f1 = ca7Var.f1();
                                TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                                tL_messages_getMessages.id.add(Integer.valueOf(f1));
                                ConnectionsManager.getInstance(p30Var.a).sendRequest(tL_messages_getMessages, new RequestDelegate() {
                                    @Override
                                    public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                        byte b2 = r5;
                                        TLRPC.Message message = null;
                                        Runnable runnable2 = runnable;
                                        boolean z2 = z;
                                        int i = f1;
                                        final p30 p30Var2 = p30Var;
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
                                                        p30Var2.G0(new ca7(p30Var2.a, message, false, true), z2, runnable2, true);
                                                        return;
                                                    } else {
                                                        am.f3(new Runnable() {
                                                            @Override
                                                            public final void run() {
                                                                byte b3 = r2;
                                                                p30 p30Var3 = p30Var2;
                                                                switch (b3) {
                                                                    case 0:
                                                                        new m41((FrameLayout) p30Var3.b, p30Var3.H0).t(jh6.a0(null, null, 2131743452, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                    default:
                                                                        new m41((FrameLayout) p30Var3.b, p30Var3.H0).t(jh6.a0(null, null, 2131743452, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                } else if (tL_error2 != null) {
                                                    am.f3(new n20(p30Var2, tL_error2, (byte) 3));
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
                                                        p30Var2.G0(new ca7(p30Var2.a, message, false, true), z2, runnable2, true);
                                                        return;
                                                    } else {
                                                        am.f3(new Runnable() {
                                                            @Override
                                                            public final void run() {
                                                                byte b3 = r2;
                                                                p30 p30Var3 = p30Var2;
                                                                switch (b3) {
                                                                    case 0:
                                                                        new m41((FrameLayout) p30Var3.b, p30Var3.H0).t(jh6.a0(null, null, 2131743452, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                    default:
                                                                        new m41((FrameLayout) p30Var3.b, p30Var3.H0).t(jh6.a0(null, null, 2131743452, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                        return;
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                } else if (tL_error2 != null) {
                                                    am.f3(new n20(p30Var2, tL_error2, (byte) 2));
                                                    return;
                                                } else {
                                                    return;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                            final int f12 = ca7Var.f1();
                            TLRPC.TL_channels_getMessages tL_channels_getMessages = new TLRPC.TL_channels_getMessages();
                            tL_channels_getMessages.channel = li7.s1(p30Var.a).h1(-ca7.B0(ca7Var.k));
                            tL_channels_getMessages.id.add(Integer.valueOf(f12));
                            ConnectionsManager.getInstance(p30Var.a).sendRequest(tL_channels_getMessages, new RequestDelegate() {
                                @Override
                                public final void run(TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                    byte b2 = r5;
                                    TLRPC.Message message = null;
                                    Runnable runnable2 = runnable;
                                    boolean z2 = z;
                                    int i = f12;
                                    final p30 p30Var2 = p30Var;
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
                                                    p30Var2.G0(new ca7(p30Var2.a, message, false, true), z2, runnable2, true);
                                                    return;
                                                } else {
                                                    am.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b3 = r2;
                                                            p30 p30Var3 = p30Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    new m41((FrameLayout) p30Var3.b, p30Var3.H0).t(jh6.a0(null, null, 2131743452, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                                default:
                                                                    new m41((FrameLayout) p30Var3.b, p30Var3.H0).t(jh6.a0(null, null, 2131743452, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            } else if (tL_error2 != null) {
                                                am.f3(new n20(p30Var2, tL_error2, (byte) 3));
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
                                                    p30Var2.G0(new ca7(p30Var2.a, message, false, true), z2, runnable2, true);
                                                    return;
                                                } else {
                                                    am.f3(new Runnable() {
                                                        @Override
                                                        public final void run() {
                                                            byte b3 = r2;
                                                            p30 p30Var3 = p30Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    new m41((FrameLayout) p30Var3.b, p30Var3.H0).t(jh6.a0(null, null, 2131743452, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                                default:
                                                                    new m41((FrameLayout) p30Var3.b, p30Var3.H0).t(jh6.a0(null, null, 2131743452, "CLIENT_MESSAGE_NOT_FOUND"), null).j();
                                                                    return;
                                                            }
                                                        }
                                                    });
                                                    return;
                                                }
                                            } else if (tL_error2 != null) {
                                                am.f3(new n20(p30Var2, tL_error2, (byte) 2));
                                                return;
                                            } else {
                                                return;
                                            }
                                    }
                                }
                            });
                            return;
                        }
                        am.f3(new n20(p30Var, tL_error, (byte) 0));
                        return;
                    }
                    am.f3(new n20(p30Var, tL_error, (byte) 1));
                }
                am.f3(new pg2(p30Var, this.d, z, document, runnable));
                return;
            default:
                final dr8 dr8Var = (dr8) callback;
                final li7 li7Var = (li7) obj3;
                final TLRPC.TL_channels_searchPosts tL_channels_searchPosts = (TLRPC.TL_channels_searchPosts) obj2;
                final ConnectionsManager connectionsManager = (ConnectionsManager) obj;
                final boolean z2 = this.b;
                final boolean z3 = this.c;
                final long j = this.d;
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.cr8.run():void");
                    }
                });
                return;
        }
    }

    public m20(dr8 dr8Var, li7 li7Var, boolean z, TLRPC.TL_channels_searchPosts tL_channels_searchPosts, boolean z2, long j, ConnectionsManager connectionsManager) {
        this.e = dr8Var;
        this.f = li7Var;
        this.b = z;
        this.g = tL_channels_searchPosts;
        this.c = z2;
        this.d = j;
        this.h = connectionsManager;
    }
}
