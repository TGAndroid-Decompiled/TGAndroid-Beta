package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class pm extends qn {
    public final byte b;

    public pm(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                qm qmVar = (qm) obj;
                if (qmVar.e != f) {
                    qmVar.e = f;
                    qmVar.g.invalidate();
                    return;
                }
                return;
            case 1:
                ((ImageReceiver) obj).i1 = f;
                return;
            case 2:
                ((ClippingImageView) obj).setAnimationProgress(f);
                return;
            case 3:
                ((PhotoViewer) obj).setAnimationValue(f);
                return;
            case 4:
                ((xf3) obj).setClipProgress(f);
                return;
            case 5:
                ((a21) obj).setInOutOffset(f);
                return;
            case 6:
                cv1.Bd = (int) f;
                return;
            case 7:
                ((ec2) obj).setTimeAlpha(f);
                return;
            case 8:
                ((u57) obj).d = f;
                return;
            case 9:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                return;
            case 10:
                ((nt8) obj).setCrossfadeProgress(f);
                return;
            case 11:
                q39 q39Var = (q39) obj;
                q39Var.H = f;
                q39Var.c();
                q39Var.invalidateSelf();
                return;
            case 12:
                q39 q39Var2 = (q39) obj;
                q39Var2.I = f;
                q39Var2.invalidateSelf();
                return;
            case 13:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                return;
            case 14:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                return;
            case 15:
                p0a p0aVar = (p0a) obj;
                if (p0aVar.a != f) {
                    p0aVar.a = f;
                    SecretMediaViewer secretMediaViewer = p0aVar.r;
                    secretMediaViewer.R.setAlpha(f);
                    if (p0aVar.b) {
                        qoa qoaVar = secretMediaViewer.R;
                        qoaVar.setPivotX(qoaVar.getWidth());
                        qoa qoaVar2 = secretMediaViewer.R;
                        qoaVar2.setPivotY(qoaVar2.getHeight());
                        float f2 = 1.0f - f;
                        float f3 = 1.0f - (0.1f * f2);
                        secretMediaViewer.R.setScaleX(f3);
                        secretMediaViewer.R.setScaleY(f3);
                        jic jicVar = secretMediaViewer.P;
                        if (jicVar.y != f2) {
                            jicVar.y = f2;
                            jicVar.v.invalidate();
                            return;
                        }
                        return;
                    }
                    if (p0aVar.c) {
                        p0aVar.setTranslationY((1.0f - f) * gl.O(24.0f));
                    }
                    secretMediaViewer.Q.setAlpha(f);
                    return;
                }
                return;
            case 16:
                lnb lnbVar = (lnb) obj;
                lnbVar.setAnimationProgress(f);
                lnbVar.invalidate();
                return;
            case 17:
                mnb mnbVar = (mnb) obj;
                mnb.a(mnbVar, f);
                mnbVar.invalidate();
                return;
            case 18:
                kob kobVar = (kob) obj;
                kob.a(kobVar, f);
                kobVar.invalidate();
                return;
            default:
                ((oec) obj).I0(f);
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((qm) obj).e);
            case 1:
                return Float.valueOf(((ImageReceiver) obj).i1);
            case 2:
                return Float.valueOf(((ClippingImageView) obj).getAnimationProgress());
            case 3:
                return Float.valueOf(((PhotoViewer) obj).getAnimationValue());
            case 4:
                return Float.valueOf(((xf3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((a21) obj).inOutOffset);
            case 6:
                return Float.valueOf(cv1.Bd);
            case 7:
                return Float.valueOf(((ec2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((u57) obj).d);
            case 9:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 10:
                return Float.valueOf(((nt8) obj).T);
            case 11:
                return Float.valueOf(((q39) obj).H);
            case 12:
                return Float.valueOf(((q39) obj).I);
            case 13:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 15:
                return Float.valueOf(((p0a) obj).a);
            case 16:
                return Float.valueOf(((lnb) obj).s);
            case 17:
                return Float.valueOf(((mnb) obj).h);
            case 18:
                return Float.valueOf(((kob) obj).f);
            default:
                return Float.valueOf(((oec) obj).y1);
        }
    }
}
