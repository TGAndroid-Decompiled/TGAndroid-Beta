package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class h17 implements RequestDelegate {
    public final byte a;
    public final l47 b;

    public h17(l47 l47Var, byte b) {
        this.a = b;
        this.b = l47Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final l47 l47Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        l47 l47Var2 = l47Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    l47 l47Var3 = l47Var;
                                    l47Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    l47Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    l47Var3.getUserConfig().u(false);
                                    l47Var3.u1(l47Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (l47Var3.currentAccount == ztc.w0) {
                                            l47Var3.n1(qy5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    l47Var2.getMessagesStorage().a.b(new k17(l47Var2, (byte) 13));
                                    l47Var2.j0[0].clear();
                                    v18.f(l47Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    l47 l47Var4 = l47Var;
                                    l47Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    l47Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    l47Var4.getUserConfig().u(false);
                                    l47Var4.u1(l47Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    l47Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    l47Var2.z1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    l47Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    l47 l47Var5 = l47Var;
                                    l47Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    l47Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    l47Var5.getUserConfig().u(false);
                                    l47Var5.u1(l47Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    l47Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    l47 l47Var6 = l47Var;
                                    l47Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    l47Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    l47Var6.getUserConfig().u(false);
                                    l47Var6.u1(l47Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 1:
                if (tL_error != null) {
                    cm.f3(new k17(l47Var, (byte) 11));
                    return;
                }
                l47Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                cm.f3(new k17(l47Var, (byte) 12));
                return;
            case 2:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        l47 l47Var2 = l47Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    l47 l47Var3 = l47Var;
                                    l47Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    l47Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    l47Var3.getUserConfig().u(false);
                                    l47Var3.u1(l47Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (l47Var3.currentAccount == ztc.w0) {
                                            l47Var3.n1(qy5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    l47Var2.getMessagesStorage().a.b(new k17(l47Var2, (byte) 13));
                                    l47Var2.j0[0].clear();
                                    v18.f(l47Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    l47 l47Var4 = l47Var;
                                    l47Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    l47Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    l47Var4.getUserConfig().u(false);
                                    l47Var4.u1(l47Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    l47Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    l47Var2.z1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    l47Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    l47 l47Var5 = l47Var;
                                    l47Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    l47Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    l47Var5.getUserConfig().u(false);
                                    l47Var5.u1(l47Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    l47Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    l47 l47Var6 = l47Var;
                                    l47Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    l47Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    l47Var6.getUserConfig().u(false);
                                    l47Var6.u1(l47Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 3:
                cm.f3(new e47((Object) l47Var, (Object) tL_error, (Object) tLObject, (byte) 0));
                return;
            case 4:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        l47 l47Var2 = l47Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    l47 l47Var3 = l47Var;
                                    l47Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    l47Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    l47Var3.getUserConfig().u(false);
                                    l47Var3.u1(l47Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (l47Var3.currentAccount == ztc.w0) {
                                            l47Var3.n1(qy5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    l47Var2.getMessagesStorage().a.b(new k17(l47Var2, (byte) 13));
                                    l47Var2.j0[0].clear();
                                    v18.f(l47Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    l47 l47Var4 = l47Var;
                                    l47Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    l47Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    l47Var4.getUserConfig().u(false);
                                    l47Var4.u1(l47Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    l47Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    l47Var2.z1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    l47Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    l47 l47Var5 = l47Var;
                                    l47Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    l47Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    l47Var5.getUserConfig().u(false);
                                    l47Var5.u1(l47Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    l47Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    l47 l47Var6 = l47Var;
                                    l47Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    l47Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    l47Var6.getUserConfig().u(false);
                                    l47Var6.u1(l47Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 5:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        l47 l47Var2 = l47Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    l47 l47Var3 = l47Var;
                                    l47Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    l47Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    l47Var3.getUserConfig().u(false);
                                    l47Var3.u1(l47Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (l47Var3.currentAccount == ztc.w0) {
                                            l47Var3.n1(qy5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    l47Var2.getMessagesStorage().a.b(new k17(l47Var2, (byte) 13));
                                    l47Var2.j0[0].clear();
                                    v18.f(l47Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    l47 l47Var4 = l47Var;
                                    l47Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    l47Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    l47Var4.getUserConfig().u(false);
                                    l47Var4.u1(l47Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    l47Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    l47Var2.z1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    l47Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    l47 l47Var5 = l47Var;
                                    l47Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    l47Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    l47Var5.getUserConfig().u(false);
                                    l47Var5.u1(l47Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    l47Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    l47 l47Var6 = l47Var;
                                    l47Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    l47Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    l47Var6.getUserConfig().u(false);
                                    l47Var6.u1(l47Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 6:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        l47 l47Var2 = l47Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    l47 l47Var3 = l47Var;
                                    l47Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    l47Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    l47Var3.getUserConfig().u(false);
                                    l47Var3.u1(l47Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (l47Var3.currentAccount == ztc.w0) {
                                            l47Var3.n1(qy5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    l47Var2.getMessagesStorage().a.b(new k17(l47Var2, (byte) 13));
                                    l47Var2.j0[0].clear();
                                    v18.f(l47Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    l47 l47Var4 = l47Var;
                                    l47Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    l47Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    l47Var4.getUserConfig().u(false);
                                    l47Var4.u1(l47Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    l47Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    l47Var2.z1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    l47Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    l47 l47Var5 = l47Var;
                                    l47Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    l47Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    l47Var5.getUserConfig().u(false);
                                    l47Var5.u1(l47Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    l47Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    l47 l47Var6 = l47Var;
                                    l47Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    l47Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    l47Var6.getUserConfig().u(false);
                                    l47Var6.u1(l47Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 7:
                if (tLObject != null) {
                    cm.f3(new o17(l47Var, (TLRPC.TL_messages_stickerSet) tLObject, (byte) 4));
                    return;
                }
                return;
            case 8:
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_help_premiumPromo) {
                    l47Var.y1((TLRPC.TL_help_premiumPromo) tLObject, currentTimeMillis, false);
                    return;
                }
                return;
            default:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        l47 l47Var2 = l47Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    l47 l47Var3 = l47Var;
                                    l47Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    l47Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    l47Var3.getUserConfig().u(false);
                                    l47Var3.u1(l47Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (l47Var3.currentAccount == ztc.w0) {
                                            l47Var3.n1(qy5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    l47Var2.getMessagesStorage().a.b(new k17(l47Var2, (byte) 13));
                                    l47Var2.j0[0].clear();
                                    v18.f(l47Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    l47 l47Var4 = l47Var;
                                    l47Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    l47Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    l47Var4.getUserConfig().u(false);
                                    l47Var4.u1(l47Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    l47Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    l47Var2.z1(0, currentTimeMillis2, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    l47Var2.z1(tL_messages_availableReactions.hash, currentTimeMillis2, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    l47 l47Var5 = l47Var;
                                    l47Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    l47Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    l47Var5.getUserConfig().u(false);
                                    l47Var5.u1(l47Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    l47Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    l47 l47Var6 = l47Var;
                                    l47Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    l47Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    l47Var6.getUserConfig().u(false);
                                    l47Var6.u1(l47Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
        }
    }
}
