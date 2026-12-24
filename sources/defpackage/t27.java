package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class t27 implements RequestDelegate {
    public final byte a;
    public final x57 b;

    public t27(x57 x57Var, byte b) {
        this.a = b;
        this.b = x57Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final x57 x57Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        x57 x57Var2 = x57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    x57 x57Var3 = x57Var;
                                    x57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    x57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    x57Var3.getUserConfig().u(false);
                                    x57Var3.v1(x57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (x57Var3.currentAccount == hwc.w0) {
                                            x57Var3.o1(xz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    x57Var2.getMessagesStorage().a.b(new w27(x57Var2, (byte) 13));
                                    x57Var2.j0[0].clear();
                                    j38.f(x57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    x57 x57Var4 = x57Var;
                                    x57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    x57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    x57Var4.getUserConfig().u(false);
                                    x57Var4.v1(x57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    x57Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    x57Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    x57Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    x57 x57Var5 = x57Var;
                                    x57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    x57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    x57Var5.getUserConfig().u(false);
                                    x57Var5.v1(x57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    x57Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    x57 x57Var6 = x57Var;
                                    x57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    x57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    x57Var6.getUserConfig().u(false);
                                    x57Var6.v1(x57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 1:
                if (tL_error != null) {
                    cn.g3(new w27(x57Var, (byte) 11));
                    return;
                }
                x57Var.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                cn.g3(new w27(x57Var, (byte) 12));
                return;
            case 2:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        x57 x57Var2 = x57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    x57 x57Var3 = x57Var;
                                    x57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    x57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    x57Var3.getUserConfig().u(false);
                                    x57Var3.v1(x57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (x57Var3.currentAccount == hwc.w0) {
                                            x57Var3.o1(xz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    x57Var2.getMessagesStorage().a.b(new w27(x57Var2, (byte) 13));
                                    x57Var2.j0[0].clear();
                                    j38.f(x57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    x57 x57Var4 = x57Var;
                                    x57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    x57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    x57Var4.getUserConfig().u(false);
                                    x57Var4.v1(x57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    x57Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    x57Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    x57Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    x57 x57Var5 = x57Var;
                                    x57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    x57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    x57Var5.getUserConfig().u(false);
                                    x57Var5.v1(x57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    x57Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    x57 x57Var6 = x57Var;
                                    x57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    x57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    x57Var6.getUserConfig().u(false);
                                    x57Var6.v1(x57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 3:
                cn.g3(new o57(x57Var, tL_error, tLObject, (byte) 0));
                return;
            case 4:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        x57 x57Var2 = x57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    x57 x57Var3 = x57Var;
                                    x57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    x57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    x57Var3.getUserConfig().u(false);
                                    x57Var3.v1(x57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (x57Var3.currentAccount == hwc.w0) {
                                            x57Var3.o1(xz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    x57Var2.getMessagesStorage().a.b(new w27(x57Var2, (byte) 13));
                                    x57Var2.j0[0].clear();
                                    j38.f(x57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    x57 x57Var4 = x57Var;
                                    x57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    x57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    x57Var4.getUserConfig().u(false);
                                    x57Var4.v1(x57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    x57Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    x57Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    x57Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    x57 x57Var5 = x57Var;
                                    x57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    x57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    x57Var5.getUserConfig().u(false);
                                    x57Var5.v1(x57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    x57Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    x57 x57Var6 = x57Var;
                                    x57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    x57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    x57Var6.getUserConfig().u(false);
                                    x57Var6.v1(x57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 5:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        x57 x57Var2 = x57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    x57 x57Var3 = x57Var;
                                    x57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    x57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    x57Var3.getUserConfig().u(false);
                                    x57Var3.v1(x57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (x57Var3.currentAccount == hwc.w0) {
                                            x57Var3.o1(xz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    x57Var2.getMessagesStorage().a.b(new w27(x57Var2, (byte) 13));
                                    x57Var2.j0[0].clear();
                                    j38.f(x57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    x57 x57Var4 = x57Var;
                                    x57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    x57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    x57Var4.getUserConfig().u(false);
                                    x57Var4.v1(x57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    x57Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    x57Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    x57Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    x57 x57Var5 = x57Var;
                                    x57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    x57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    x57Var5.getUserConfig().u(false);
                                    x57Var5.v1(x57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    x57Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    x57 x57Var6 = x57Var;
                                    x57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    x57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    x57Var6.getUserConfig().u(false);
                                    x57Var6.v1(x57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 6:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        x57 x57Var2 = x57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    x57 x57Var3 = x57Var;
                                    x57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    x57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    x57Var3.getUserConfig().u(false);
                                    x57Var3.v1(x57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (x57Var3.currentAccount == hwc.w0) {
                                            x57Var3.o1(xz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    x57Var2.getMessagesStorage().a.b(new w27(x57Var2, (byte) 13));
                                    x57Var2.j0[0].clear();
                                    j38.f(x57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    x57 x57Var4 = x57Var;
                                    x57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    x57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    x57Var4.getUserConfig().u(false);
                                    x57Var4.v1(x57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    x57Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    x57Var2.A1(0, currentTimeMillis, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    x57Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    x57 x57Var5 = x57Var;
                                    x57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    x57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    x57Var5.getUserConfig().u(false);
                                    x57Var5.v1(x57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    x57Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    x57 x57Var6 = x57Var;
                                    x57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    x57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    x57Var6.getUserConfig().u(false);
                                    x57Var6.v1(x57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 7:
                if (tLObject != null) {
                    cn.g3(new s27(x57Var, (TLRPC.TL_messages_stickerSet) tLObject, (byte) 0));
                    return;
                }
                return;
            case 8:
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_help_premiumPromo) {
                    x57Var.z1((TLRPC.TL_help_premiumPromo) tLObject, currentTimeMillis, false);
                    return;
                }
                return;
            default:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        x57 x57Var2 = x57Var;
                        TLObject tLObject2 = tLObject;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    x57 x57Var3 = x57Var;
                                    x57Var3.getUserConfig().h0 = tL_messages_stickerSet.set.short_name;
                                    x57Var3.getUserConfig().l0 = System.currentTimeMillis();
                                    x57Var3.getUserConfig().u(false);
                                    x57Var3.v1(x57Var3.getUserConfig().h0, false, tL_messages_stickerSet, false, (int) (System.currentTimeMillis() / 1000));
                                    for (int i = 0; i < tL_messages_stickerSet.documents.size(); i++) {
                                        if (x57Var3.currentAccount == hwc.w0) {
                                            x57Var3.o1(xz5.b(tL_messages_stickerSet.documents.get(i)), 0);
                                        }
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                                    x57Var2.getMessagesStorage().a.b(new w27(x57Var2, (byte) 13));
                                    x57Var2.j0[0].clear();
                                    j38.f(x57Var2.currentAccount).k(89, Boolean.FALSE, 0);
                                    return;
                                }
                                return;
                            case 2:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    x57 x57Var4 = x57Var;
                                    x57Var4.getUserConfig().f0 = tL_messages_stickerSet2.set.short_name;
                                    x57Var4.getUserConfig().j0 = System.currentTimeMillis();
                                    x57Var4.getUserConfig().u(false);
                                    x57Var4.v1(x57Var4.getUserConfig().f0, false, tL_messages_stickerSet2, false, (int) (System.currentTimeMillis() / 1000));
                                    x57Var4.getNotificationCenter().k(196, new Object[0]);
                                    return;
                                }
                                return;
                            case 3:
                                int currentTimeMillis2 = (int) (System.currentTimeMillis() / 1000);
                                if (tLObject2 instanceof TLRPC.TL_messages_availableReactionsNotModified) {
                                    x57Var2.A1(0, currentTimeMillis2, null, false);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_messages_availableReactions) {
                                    TLRPC.TL_messages_availableReactions tL_messages_availableReactions = (TLRPC.TL_messages_availableReactions) tLObject2;
                                    x57Var2.A1(tL_messages_availableReactions.hash, currentTimeMillis2, tL_messages_availableReactions.reactions, false);
                                    return;
                                } else {
                                    return;
                                }
                            case 4:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    x57 x57Var5 = x57Var;
                                    x57Var5.getUserConfig().g0 = tL_messages_stickerSet3.set.short_name;
                                    x57Var5.getUserConfig().k0 = System.currentTimeMillis();
                                    x57Var5.getUserConfig().u(false);
                                    x57Var5.v1(x57Var5.getUserConfig().g0, false, tL_messages_stickerSet3, false, (int) (System.currentTimeMillis() / 1000));
                                    x57Var5.getNotificationCenter().k(197, new Object[0]);
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_messages_stickerSet) {
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) tLObject2;
                                    x57 x57Var6 = x57Var;
                                    x57Var6.getUserConfig().i0 = tL_messages_stickerSet4.set.short_name;
                                    x57Var6.getUserConfig().m0 = System.currentTimeMillis();
                                    x57Var6.getUserConfig().u(false);
                                    x57Var6.v1(x57Var6.getUserConfig().i0, false, tL_messages_stickerSet4, false, (int) (System.currentTimeMillis() / 1000));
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
