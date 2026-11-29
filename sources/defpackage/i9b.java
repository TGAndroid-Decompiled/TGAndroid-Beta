package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class i9b implements hfb {
    public final u99 a;
    public final bu8 b;
    public final int[] c;
    public final boolean d;
    public h9b e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public i9b(u99 u99Var, boolean z) {
        this.c = new int[2];
        this.a = u99Var;
        this.d = z;
        this.b = null;
    }

    public static i9b a(u99 u99Var) {
        return new i9b(u99Var, false);
    }

    @Override
    public final void D(long j, int i, g88 g88Var) {
        ArrayList arrayList;
        int i2 = 0;
        u99 u99Var = this.a;
        if (u99Var != null) {
            if (u99Var.getParent() instanceof yh3) {
                yh3 yh3Var = (yh3) u99Var.getParent();
                if (yh3Var.k(j)) {
                    yh3Var.c0.add(g88Var);
                    return;
                } else {
                    g88Var.run();
                    return;
                }
            } else if (u99Var.getParent() instanceof r6a) {
                r6a r6aVar = (r6a) u99Var.getParent();
                we4 we4Var = r6aVar.y;
                n6a n6aVar = r6aVar.x;
                if (n6aVar != null && (arrayList = n6aVar.c) != null && we4Var != null) {
                    while (true) {
                        if (i2 < arrayList.size()) {
                            k6a k6aVar = (k6a) arrayList.get(i2);
                            if (k6aVar != null) {
                                TL_stories.StoryReaction storyReaction = k6aVar.c;
                                if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                                    TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction;
                                    if (tL_storyReactionPublicRepost.story != null && fh3.n(tL_storyReactionPublicRepost.peer_id) == j && tL_storyReactionPublicRepost.story.id == i) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i2++;
                        } else {
                            i2 = -1;
                            break;
                        }
                    }
                    if (i2 >= 0) {
                        int K0 = we4Var.K0();
                        int M0 = we4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            we4Var.g1(i2, hm.L(60.0f));
                            u99Var.post(g88Var);
                            return;
                        }
                    }
                }
                g88Var.run();
                return;
            }
        }
        if (this.d) {
            z8b P1 = ye7.t1(aec.t0).P1();
            ArrayList arrayList2 = P1.h;
            P1.u(arrayList2);
            Collections.sort(arrayList2, P1.J);
            op7.f(P1.a).k(op7.y5, new Object[0]);
        }
        g88Var.run();
    }

    public final void b(ifb ifbVar) {
        View view = ifbVar.g;
        if (view == null) {
            return;
        }
        if (view instanceof g9b) {
            int[] iArr = this.c;
            ((g9b) view).b(iArr);
            ifbVar.h = iArr[0];
            ifbVar.i = iArr[1] - this.s;
        } else if (view instanceof sm0) {
            ifbVar.h = ((sm0) view).f3;
            ifbVar.i = (view.getMeasuredHeight() - ifbVar.g.getPaddingBottom()) - this.s;
        } else {
            ifbVar.h = view.getPaddingTop();
            ifbVar.i = (ifbVar.g.getMeasuredHeight() - ifbVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override
    public final void j(boolean z) {
        h9b h9bVar = this.e;
        if (h9bVar != null) {
            h9bVar.j(z);
        }
    }

    @Override
    public final boolean l(long j, int i, int i2, int i3, ifb ifbVar) {
        yh3 yh3Var;
        ViewGroup viewGroup;
        boolean z;
        ffb ffbVar = null;
        ifbVar.a = null;
        ifbVar.b = null;
        ifbVar.c = null;
        ifbVar.e = null;
        u99 u99Var = this.a;
        if (u99Var != null && (u99Var.getParent() instanceof yh3)) {
            yh3Var = (yh3) u99Var.getParent();
        } else {
            yh3Var = null;
        }
        if (yh3Var != null && !yh3Var.g()) {
            viewGroup = yh3Var.r;
        } else {
            viewGroup = u99Var;
        }
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        if (viewGroup != null) {
            int i4 = 0;
            while (i4 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof xh3) {
                    xh3 xh3Var = (xh3) childAt;
                    if (xh3Var.F == j) {
                        ifbVar.a = childAt;
                        ifbVar.b = xh3Var.r;
                        ifbVar.m = xh3Var.P;
                        ifbVar.d = xh3Var.S;
                        yh3 yh3Var2 = (yh3) xh3Var.getParent().getParent();
                        ifbVar.g = yh3Var2;
                        ifbVar.i = 0.0f;
                        ifbVar.h = 0.0f;
                        ifbVar.k = 1.0f;
                        if (xh3Var.H && yh3Var2.g()) {
                            ifbVar.f = new eha(new Path(), (byte) 20);
                            return true;
                        }
                        ifbVar.f = ffbVar;
                        return true;
                    }
                } else if (childAt instanceof xg3) {
                    xg3 xg3Var = (xg3) childAt;
                    ImageReceiver imageReceiver = xg3Var.Z1;
                    pg3 pg3Var = xg3Var.v0;
                    int i5 = (xg3Var.getDialogId() > j ? 1 : (xg3Var.getDialogId() == j ? 0 : -1));
                    boolean z2 = this.d;
                    if ((i5 == 0 && !z2) || (z2 && xg3Var.W())) {
                        ifbVar.a = childAt;
                        ifbVar.m = pg3Var;
                        ifbVar.b = imageReceiver;
                        ifbVar.g = (View) xg3Var.getParent();
                        if (z2) {
                            ifbVar.l = imageReceiver;
                            boolean z3 = pg3Var.w;
                        }
                        ifbVar.k = 1.0f;
                        b(ifbVar);
                        return true;
                    }
                } else if (childAt instanceof bd2) {
                    bd2 bd2Var = (bd2) childAt;
                    if (bd2Var.getMessageObject().e1() == i) {
                        ifbVar.a = childAt;
                        if (i3 != 1 && i3 != 2) {
                            ifbVar.c = bd2Var.T7;
                        } else {
                            ifbVar.c = bd2Var.getPhotoImage();
                        }
                        ifbVar.g = (View) bd2Var.getParent();
                        ifbVar.k = 1.0f;
                        b(ifbVar);
                        return true;
                    }
                } else if (childAt instanceof dm1) {
                    dm1 dm1Var = (dm1) childAt;
                    if (dm1Var.getMessageObject().e1() == i) {
                        ifbVar.a = childAt;
                        if (dm1Var.getMessageObject().k.media.storyItem.noforwards) {
                            ifbVar.b = dm1Var.getPhotoImage();
                        } else {
                            ifbVar.c = dm1Var.getPhotoImage();
                        }
                        ifbVar.g = (View) dm1Var.getParent();
                        ifbVar.k = 1.0f;
                        b(ifbVar);
                        return true;
                    }
                } else if ((childAt instanceof dma) && u99Var != null) {
                    dma dmaVar = (dma) childAt;
                    s67 messageObject = dmaVar.getMessageObject();
                    if ((dmaVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.w4() && messageObject.e1() == i2 && messageObject.l.dialogId == j)) {
                        b99 fastScroll = u99Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        ifbVar.a = childAt;
                        ifbVar.c = dmaVar.c;
                        ifbVar.e = new w68(dmaVar, fastScroll, iArr, (byte) 15);
                        ifbVar.g = (View) dmaVar.getParent();
                        ifbVar.k = 1.0f;
                        b(ifbVar);
                        return true;
                    }
                } else if (childAt instanceof xdc) {
                    xdc xdcVar = (xdc) childAt;
                    if (xdcVar.getDialogId() == j) {
                        mc0 mc0Var = xdcVar.a;
                        ifbVar.a = mc0Var;
                        ifbVar.m = xdcVar.U;
                        ifbVar.b = mc0Var.getImageReceiver();
                        ifbVar.g = (View) xdcVar.getParent();
                        ifbVar.k = 1.0f;
                        b(ifbVar);
                        return true;
                    }
                } else if (childAt instanceof t59) {
                    t59 t59Var = (t59) childAt;
                    df0 df0Var = t59Var.h;
                    if (t59Var.E != j) {
                        continue;
                    } else {
                        if (df0Var != null && df0Var.getImageReceiver() != null && df0Var.getImageReceiver().T != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (t59Var.n == i2 && z) {
                            ifbVar.a = df0Var;
                            ifbVar.c = df0Var.getImageReceiver();
                            ifbVar.g = (View) t59Var.getParent();
                            float alphaInternal = t59Var.getAlphaInternal() * t59Var.getAlpha();
                            ifbVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                ifbVar.j = paint;
                                paint.setColor(brb.v0(brb.h5, t59Var.getResourcesProvider()));
                            }
                            b(ifbVar);
                            return true;
                        } else if (!z) {
                            s59 s59Var = t59Var.c;
                            ifbVar.a = s59Var;
                            ifbVar.m = t59Var.F;
                            ifbVar.b = s59Var.getImageReceiver();
                            ifbVar.g = (View) t59Var.getParent();
                            float alphaInternal2 = t59Var.getAlphaInternal() * t59Var.getAlpha();
                            ifbVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                ifbVar.j = paint2;
                                paint2.setColor(brb.v0(brb.h5, t59Var.getResourcesProvider()));
                            }
                            b(ifbVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof rx8) {
                    rx8 rx8Var = (rx8) childAt;
                    if (rx8Var.getDialogId() == j) {
                        ifbVar.a = rx8Var;
                        ifbVar.m = rx8Var.w0;
                        ifbVar.b = rx8Var.r;
                        ifbVar.g = (View) rx8Var.getParent();
                        ifbVar.k = 1.0f;
                        b(ifbVar);
                        return true;
                    }
                } else if (childAt instanceof t4b) {
                    t4b t4bVar = (t4b) childAt;
                    if (t4bVar.getPostInfo().b() == i2) {
                        ifbVar.a = t4bVar.getImageView();
                        ifbVar.m = t4bVar.getStoryAvatarParams();
                        ifbVar.c = t4bVar.getImageView().getImageReceiver();
                        ifbVar.g = (View) t4bVar.getParent();
                        ifbVar.k = 1.0f;
                        b(ifbVar);
                        return true;
                    }
                } else if (childAt instanceof ll6) {
                    ll6 ll6Var = (ll6) childAt;
                    if (ll6Var.getStoryItem() != null && ll6Var.getStoryItem().dialogId == j && ll6Var.getStoryItem().messageId == i) {
                        ifbVar.a = ll6Var.getAvatarImageView();
                        ifbVar.m = ll6Var.getStoryAvatarParams();
                        ifbVar.b = ll6Var.getAvatarImageView().getImageReceiver();
                        ifbVar.g = (View) ll6Var.getParent();
                        ifbVar.k = 1.0f;
                        b(ifbVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                ffbVar = null;
            }
        }
        return false;
    }

    public i9b(bu8 bu8Var) {
        this.c = new int[2];
        this.b = bu8Var;
        this.a = null;
    }
}
