package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class a9b implements yeb {
    public final l99 a;
    public final st8 b;
    public final int[] c;
    public final boolean d;
    public z8b e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public a9b(l99 l99Var, boolean z) {
        this.c = new int[2];
        this.a = l99Var;
        this.d = z;
        this.b = null;
    }

    public static a9b a(l99 l99Var) {
        return new a9b(l99Var, false);
    }

    public final void b(zeb zebVar) {
        View view = zebVar.g;
        if (view == null) {
            return;
        }
        if (view instanceof y8b) {
            int[] iArr = this.c;
            ((y8b) view).b(iArr);
            zebVar.h = iArr[0];
            zebVar.i = iArr[1] - this.s;
        } else if (view instanceof sl0) {
            zebVar.h = ((sl0) view).f3;
            zebVar.i = (view.getMeasuredHeight() - zebVar.g.getPaddingBottom()) - this.s;
        } else {
            zebVar.h = view.getPaddingTop();
            zebVar.i = (zebVar.g.getMeasuredHeight() - zebVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override
    public final void f(boolean z) {
        z8b z8bVar = this.e;
        if (z8bVar != null) {
            z8bVar.f(z);
        }
    }

    @Override
    public final boolean j(long j, int i, int i2, int i3, zeb zebVar) {
        yg3 yg3Var;
        ViewGroup viewGroup;
        boolean z;
        web webVar = null;
        zebVar.a = null;
        zebVar.b = null;
        zebVar.c = null;
        zebVar.e = null;
        l99 l99Var = this.a;
        if (l99Var != null && (l99Var.getParent() instanceof yg3)) {
            yg3Var = (yg3) l99Var.getParent();
        } else {
            yg3Var = null;
        }
        if (yg3Var != null && !yg3Var.g()) {
            viewGroup = yg3Var.r;
        } else {
            viewGroup = l99Var;
        }
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        if (viewGroup != null) {
            int i4 = 0;
            while (i4 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof xg3) {
                    xg3 xg3Var = (xg3) childAt;
                    if (xg3Var.F == j) {
                        zebVar.a = childAt;
                        zebVar.b = xg3Var.r;
                        zebVar.m = xg3Var.P;
                        zebVar.d = xg3Var.S;
                        yg3 yg3Var2 = (yg3) xg3Var.getParent().getParent();
                        zebVar.g = yg3Var2;
                        zebVar.i = 0.0f;
                        zebVar.h = 0.0f;
                        zebVar.k = 1.0f;
                        if (xg3Var.H && yg3Var2.g()) {
                            zebVar.f = new qia(new Path(), (byte) 18);
                            return true;
                        }
                        zebVar.f = webVar;
                        return true;
                    }
                } else if (childAt instanceof xf3) {
                    xf3 xf3Var = (xf3) childAt;
                    ImageReceiver imageReceiver = xf3Var.Z1;
                    pf3 pf3Var = xf3Var.v0;
                    int i5 = (xf3Var.getDialogId() > j ? 1 : (xf3Var.getDialogId() == j ? 0 : -1));
                    boolean z2 = this.d;
                    if ((i5 == 0 && !z2) || (z2 && xf3Var.W())) {
                        zebVar.a = childAt;
                        zebVar.m = pf3Var;
                        zebVar.b = imageReceiver;
                        zebVar.g = (View) xf3Var.getParent();
                        if (z2) {
                            zebVar.l = imageReceiver;
                            boolean z3 = pf3Var.w;
                        }
                        zebVar.k = 1.0f;
                        b(zebVar);
                        return true;
                    }
                } else if (childAt instanceof ec2) {
                    ec2 ec2Var = (ec2) childAt;
                    if (ec2Var.getMessageObject().e1() == i) {
                        zebVar.a = childAt;
                        if (i3 != 1 && i3 != 2) {
                            zebVar.c = ec2Var.T7;
                        } else {
                            zebVar.c = ec2Var.getPhotoImage();
                        }
                        zebVar.g = (View) ec2Var.getParent();
                        zebVar.k = 1.0f;
                        b(zebVar);
                        return true;
                    }
                } else if (childAt instanceof fl1) {
                    fl1 fl1Var = (fl1) childAt;
                    if (fl1Var.getMessageObject().e1() == i) {
                        zebVar.a = childAt;
                        if (fl1Var.getMessageObject().k.media.storyItem.noforwards) {
                            zebVar.b = fl1Var.getPhotoImage();
                        } else {
                            zebVar.c = fl1Var.getPhotoImage();
                        }
                        zebVar.g = (View) fl1Var.getParent();
                        zebVar.k = 1.0f;
                        b(zebVar);
                        return true;
                    }
                } else if ((childAt instanceof vla) && l99Var != null) {
                    vla vlaVar = (vla) childAt;
                    y57 messageObject = vlaVar.getMessageObject();
                    if ((vlaVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.w4() && messageObject.e1() == i2 && messageObject.l.dialogId == j)) {
                        s89 fastScroll = l99Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        zebVar.a = childAt;
                        zebVar.c = vlaVar.c;
                        zebVar.e = new n68(vlaVar, fastScroll, iArr, (byte) 15);
                        zebVar.g = (View) vlaVar.getParent();
                        zebVar.k = 1.0f;
                        b(zebVar);
                        return true;
                    }
                } else if (childAt instanceof mdc) {
                    mdc mdcVar = (mdc) childAt;
                    if (mdcVar.getDialogId() == j) {
                        mb0 mb0Var = mdcVar.a;
                        zebVar.a = mb0Var;
                        zebVar.m = mdcVar.U;
                        zebVar.b = mb0Var.getImageReceiver();
                        zebVar.g = (View) mdcVar.getParent();
                        zebVar.k = 1.0f;
                        b(zebVar);
                        return true;
                    }
                } else if (childAt instanceof m59) {
                    m59 m59Var = (m59) childAt;
                    de0 de0Var = m59Var.h;
                    if (m59Var.E != j) {
                        continue;
                    } else {
                        if (de0Var != null && de0Var.getImageReceiver() != null && de0Var.getImageReceiver().T != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (m59Var.n == i2 && z) {
                            zebVar.a = de0Var;
                            zebVar.c = de0Var.getImageReceiver();
                            zebVar.g = (View) m59Var.getParent();
                            float alphaInternal = m59Var.getAlphaInternal() * m59Var.getAlpha();
                            zebVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                zebVar.j = paint;
                                paint.setColor(pqb.v0(pqb.h5, m59Var.getResourcesProvider()));
                            }
                            b(zebVar);
                            return true;
                        } else if (!z) {
                            l59 l59Var = m59Var.c;
                            zebVar.a = l59Var;
                            zebVar.m = m59Var.F;
                            zebVar.b = l59Var.getImageReceiver();
                            zebVar.g = (View) m59Var.getParent();
                            float alphaInternal2 = m59Var.getAlphaInternal() * m59Var.getAlpha();
                            zebVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                zebVar.j = paint2;
                                paint2.setColor(pqb.v0(pqb.h5, m59Var.getResourcesProvider()));
                            }
                            b(zebVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof hx8) {
                    hx8 hx8Var = (hx8) childAt;
                    if (hx8Var.getDialogId() == j) {
                        zebVar.a = hx8Var;
                        zebVar.m = hx8Var.w0;
                        zebVar.b = hx8Var.r;
                        zebVar.g = (View) hx8Var.getParent();
                        zebVar.k = 1.0f;
                        b(zebVar);
                        return true;
                    }
                } else if (childAt instanceof n4b) {
                    n4b n4bVar = (n4b) childAt;
                    if (n4bVar.getPostInfo().b() == i2) {
                        zebVar.a = n4bVar.getImageView();
                        zebVar.m = n4bVar.getStoryAvatarParams();
                        zebVar.c = n4bVar.getImageView().getImageReceiver();
                        zebVar.g = (View) n4bVar.getParent();
                        zebVar.k = 1.0f;
                        b(zebVar);
                        return true;
                    }
                } else if (childAt instanceof qk6) {
                    qk6 qk6Var = (qk6) childAt;
                    if (qk6Var.getStoryItem() != null && qk6Var.getStoryItem().dialogId == j && qk6Var.getStoryItem().messageId == i) {
                        zebVar.a = qk6Var.getAvatarImageView();
                        zebVar.m = qk6Var.getStoryAvatarParams();
                        zebVar.b = qk6Var.getAvatarImageView().getImageReceiver();
                        zebVar.g = (View) qk6Var.getParent();
                        zebVar.k = 1.0f;
                        b(zebVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                webVar = null;
            }
        }
        return false;
    }

    @Override
    public final void x(long j, int i, v78 v78Var) {
        ArrayList arrayList;
        int i2 = 0;
        l99 l99Var = this.a;
        if (l99Var != null) {
            if (l99Var.getParent() instanceof yg3) {
                yg3 yg3Var = (yg3) l99Var.getParent();
                if (yg3Var.k(j)) {
                    yg3Var.c0.add(v78Var);
                    return;
                } else {
                    v78Var.run();
                    return;
                }
            } else if (l99Var.getParent() instanceof k6a) {
                k6a k6aVar = (k6a) l99Var.getParent();
                pe4 pe4Var = k6aVar.y;
                g6a g6aVar = k6aVar.x;
                if (g6aVar != null && (arrayList = g6aVar.c) != null && pe4Var != null) {
                    while (true) {
                        if (i2 < arrayList.size()) {
                            d6a d6aVar = (d6a) arrayList.get(i2);
                            if (d6aVar != null) {
                                TL_stories.StoryReaction storyReaction = d6aVar.c;
                                if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                                    TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction;
                                    if (tL_storyReactionPublicRepost.story != null && fg3.n(tL_storyReactionPublicRepost.peer_id) == j && tL_storyReactionPublicRepost.story.id == i) {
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
                        int K0 = pe4Var.K0();
                        int M0 = pe4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            pe4Var.g1(i2, gl.M(60.0f));
                            l99Var.post(v78Var);
                            return;
                        }
                    }
                }
                v78Var.run();
                return;
            }
        }
        if (this.d) {
            s8b O1 = ce7.s1(pdc.t0).O1();
            ArrayList arrayList2 = O1.h;
            O1.u(arrayList2);
            Collections.sort(arrayList2, O1.J);
            ep7.f(O1.a).k(ep7.y5, new Object[0]);
        }
        v78Var.run();
    }

    public a9b(st8 st8Var) {
        this.c = new int[2];
        this.b = st8Var;
        this.a = null;
    }
}
