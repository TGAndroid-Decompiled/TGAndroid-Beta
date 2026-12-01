package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.ui.o;
public final class cv3 implements ActionMode.Callback {
    public final byte a;
    public Object b;
    public final Object c;

    public cv3(nrb nrbVar) {
        this.a = (byte) 1;
        this.c = nrbVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        boolean z;
        ue6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        if (((nrb) this.c).k0 != null && ((String) this.b) != null && !wi9.b0().contains((String) this.b)) {
            z = true;
        } else {
            z = false;
        }
        findItem.setVisible(z);
    }

    @Override
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        z77 z77Var;
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((fv3) obj).H(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                nrb nrbVar = (nrb) obj;
                lbb lbbVar = nrbVar.m0;
                if (nrbVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (nrbVar.w() && nrbVar.a()) {
                            if (!nrbVar.B()) {
                                CharSequence q = nrbVar.q();
                                if (q != null) {
                                    gl.g(q);
                                }
                            }
                            nrbVar.t();
                            nrbVar.e(true);
                            s5f s5fVar = nrbVar.D;
                            if (s5fVar != null) {
                                s5fVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!nrbVar.I() && (r = nrbVar.r(nrbVar.W, false)) != null) {
                            nrbVar.u = 0;
                            nrbVar.v = r.length();
                            nrbVar.t();
                            nrbVar.v();
                            gl.r(lbbVar);
                            gl.d3(lbbVar);
                        }
                    } else if (itemId == 3) {
                        if (nrbVar.k0 != null) {
                            String language = ue6.D0().y.getLanguage();
                            vs vsVar = nrbVar.k0;
                            CharSequence q2 = nrbVar.q();
                            lbb lbbVar2 = new lbb(this, (byte) 23);
                            o oVar = vsVar.a;
                            r8c.L0(oVar.M, oVar.N, (String) this.b, language, q2, null, lbbVar2);
                        }
                        nrbVar.t();
                    } else if (itemId == 2131296504) {
                        if (nrbVar.w()) {
                            irb irbVar = nrbVar.W;
                            if (irbVar instanceof yc2) {
                                z77Var = ((yc2) irbVar).getMessageObject();
                            } else {
                                z77Var = null;
                            }
                            if (z77Var != null && nrbVar.q() != null) {
                                nrbVar.H(nrbVar.u, nrbVar.v, z77Var);
                                nrbVar.e(true);
                            }
                        }
                        nrbVar.t();
                    } else if (itemId == 16908320) {
                        nrbVar.C();
                        nrbVar.t();
                    } else if (itemId == 16908322) {
                        nrbVar.G();
                        nrbVar.t();
                    } else {
                        nrbVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((fv3) this.c).F();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, 16908321, 0, 17039361);
                menu.add(0, 2131296504, 1, ue6.M0(2131746159, null));
                menu.add(0, 3, 2, ue6.M0(2131743603, null));
                menu.add(0, 16908320, 3, 17039363);
                menu.add(0, 16908322, 4, 17039371);
                menu.add(0, 16908319, 5, 17039373);
                return true;
        }
    }

    @Override
    public final void onDestroyActionMode(ActionMode actionMode) {
        switch (this.a) {
            case 0:
                ((fv3) this.c).E();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        nrb nrbVar;
        irb irbVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(2131296504);
                if (findItem != null) {
                    findItem.setVisible(((nrb) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(16908321);
                if (findItem2 != null) {
                    findItem2.setVisible(((nrb) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(16908319);
                if (findItem3 != null && (irbVar = (nrbVar = (nrb) this.c).W) != null) {
                    CharSequence r = nrbVar.r(irbVar, false);
                    if (!((nrb) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((nrb) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        nrb nrbVar2 = (nrb) this.c;
                        if (!nrbVar2.Z && (nrbVar2.u > 0 || nrbVar2.v < r.length() - 1)) {
                            findItem3.setVisible(true);
                        } else {
                            findItem3.setVisible(false);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(16908320);
                if (findItem4 != null) {
                    findItem4.setVisible(((nrb) this.c) instanceof sm9);
                }
                MenuItem findItem5 = menu.findItem(16908322);
                if (findItem5 != null) {
                    nrb nrbVar3 = (nrb) this.c;
                    if (nrbVar3 instanceof sm9) {
                        try {
                            mrb mrbVar = nrbVar3.C;
                            if (mrbVar != null) {
                                context = mrbVar.getContext();
                            } else {
                                context = a.b;
                            }
                        } catch (Exception unused) {
                        }
                        if (context != null && (clipboardManager = (ClipboardManager) context.getSystemService("clipboard")) != null) {
                            if (clipboardManager.hasPrimaryClip()) {
                                z = true;
                                findItem5.setVisible(z);
                            }
                        }
                    }
                    z = false;
                    findItem5.setVisible(z);
                }
                nrb nrbVar4 = (nrb) this.c;
                if (nrbVar4.k0 != null && nrbVar4.q() != null) {
                    ixe.b(((nrb) this.c).q().toString(), new zqb(this, menu), new zqb(this, menu), false);
                } else {
                    this.b = null;
                    b(menu);
                }
                return true;
        }
    }

    public cv3(fv3 fv3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = fv3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
