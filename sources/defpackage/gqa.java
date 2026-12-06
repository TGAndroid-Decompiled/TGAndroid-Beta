package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class gqa implements ut7 {
    public boolean E;
    public final zfa F;
    public boolean f;
    public boolean h;
    public final dqa[] n;
    public final long r;
    public final long s;
    public long w;
    public final e x;
    public int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public int[] b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final int[] c = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final int[] d = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final int[] e = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final ArrayList y = new ArrayList();

    public gqa(e eVar) {
        int i;
        TLRPC.ChatFull N0;
        this.x = eVar;
        if (eVar instanceof q02) {
            q02 q02Var = (q02) eVar;
            long a = q02Var.a();
            this.r = a;
            this.w = q02Var.N();
            this.s = q02Var.c();
            if (a != eVar.getUserConfig().e()) {
                eVar.getMessagesController().F1().f(a, new mkc(this) {
                    public final gqa b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void a(Object obj) {
                        byte b = r2;
                        int i2 = 0;
                        gqa gqaVar = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b) {
                            case 0:
                                ArrayList arrayList = gqaVar.y;
                                boolean booleanValue = bool.booleanValue();
                                gqaVar.f = booleanValue;
                                gqaVar.h = true;
                                if (booleanValue) {
                                    int size = arrayList.size();
                                    while (i2 < size) {
                                        ((hqa) arrayList.get(i2)).R();
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ArrayList arrayList2 = gqaVar.y;
                                boolean booleanValue2 = bool.booleanValue();
                                gqaVar.f = booleanValue2;
                                gqaVar.h = true;
                                if (booleanValue2) {
                                    int size2 = arrayList2.size();
                                    while (i2 < size2) {
                                        ((hqa) arrayList2.get(i2)).R();
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
        } else if (eVar instanceof ProfileActivity) {
            ProfileActivity profileActivity = (ProfileActivity) eVar;
            if (profileActivity.h1) {
                this.r = profileActivity.getUserConfig().e();
                this.s = profileActivity.a();
            } else {
                long a2 = profileActivity.a();
                this.r = a2;
                this.s = profileActivity.g1;
                TLRPC.ChatFull chatFull = profileActivity.v2;
                if (chatFull != null) {
                    c(chatFull);
                }
                if (a2 != eVar.getUserConfig().e()) {
                    eVar.getMessagesController().F1().f(a2, new mkc(this) {
                        public final gqa b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(Object obj) {
                            byte b = r2;
                            int i2 = 0;
                            gqa gqaVar = this.b;
                            Boolean bool = (Boolean) obj;
                            switch (b) {
                                case 0:
                                    ArrayList arrayList = gqaVar.y;
                                    boolean booleanValue = bool.booleanValue();
                                    gqaVar.f = booleanValue;
                                    gqaVar.h = true;
                                    if (booleanValue) {
                                        int size = arrayList.size();
                                        while (i2 < size) {
                                            ((hqa) arrayList.get(i2)).R();
                                            i2++;
                                        }
                                        return;
                                    }
                                    return;
                                default:
                                    ArrayList arrayList2 = gqaVar.y;
                                    boolean booleanValue2 = bool.booleanValue();
                                    gqaVar.f = booleanValue2;
                                    gqaVar.h = true;
                                    if (booleanValue2) {
                                        int size2 = arrayList2.size();
                                        while (i2 < size2) {
                                            ((hqa) arrayList2.get(i2)).R();
                                            i2++;
                                        }
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                }
            }
        } else if (eVar instanceof vq6) {
            this.r = ((vq6) eVar).e;
        } else if (eVar instanceof xl3) {
            this.r = eVar.getUserConfig().e();
        }
        if (this.w == 0 && ai3.y(this.r) && (N0 = eVar.getMessagesController().N0(-this.r)) != null) {
            long j = N0.migrated_from_chat_id;
            if (j != 0) {
                this.w = -j;
            }
        }
        this.n = new dqa[9];
        int i2 = 0;
        while (true) {
            dqa[] dqaVarArr = this.n;
            if (i2 >= dqaVarArr.length) {
                break;
            }
            dqaVarArr[i2] = new dqa();
            dqa dqaVar = this.n[i2];
            if (ai3.B(this.r)) {
                i = Integer.MIN_VALUE;
            } else {
                i = Integer.MAX_VALUE;
            }
            dqaVar.j[0] = i;
            this.n[i2].j[1] = Integer.MAX_VALUE;
            i2++;
        }
        a();
        e eVar2 = this.x;
        if (eVar2 == null) {
            this.F = null;
            return;
        }
        yt7 notificationCenter = eVar2.getNotificationCenter();
        notificationCenter.getClass();
        zfa zfaVar = new zfa(notificationCenter, this);
        zfaVar.b(yt7.Z);
        zfaVar.b(yt7.Y);
        zfaVar.b(1);
        zfaVar.b(yt7.J);
        zfaVar.b(yt7.X);
        zfaVar.b(yt7.v);
        zfaVar.b(yt7.o0);
        zfaVar.b(yt7.V);
        zfaVar.b(yt7.a2);
        zfaVar.b(yt7.C5);
        zfaVar.b(yt7.j3);
        this.F = zfaVar;
    }

    public final void a() {
        e eVar = this.x;
        if (eVar != null) {
            yw6 mediaDataController = eVar.getMediaDataController();
            long j = this.s;
            mediaDataController.g0(this.r, eVar.getClassGuid(), j);
            if (this.w != 0) {
                eVar.getMediaDataController().g0(this.w, eVar.getClassGuid(), this.s);
            }
        }
    }

    public final void b(e eVar) {
        if (eVar == this.x) {
            this.y.clear();
            zfa zfaVar = this.F;
            if (zfaVar != null) {
                zfaVar.a();
            }
        }
    }

    public final void c(TLRPC.ChatFull chatFull) {
        e eVar = this.x;
        if (eVar != null && chatFull != null) {
            long j = chatFull.migrated_from_chat_id;
            if (j != 0 && this.w == 0) {
                this.w = -j;
                eVar.getMediaDataController().g0(this.w, eVar.getClassGuid(), this.s);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int r27, int r28, java.lang.Object... r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gqa.didReceivedNotification(int, int, java.lang.Object[]):void");
    }
}
