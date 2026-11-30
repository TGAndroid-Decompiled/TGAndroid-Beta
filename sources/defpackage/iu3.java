package defpackage;

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.ui.o;
public final class iu3 implements ActionMode.Callback {
    public final byte a;
    public Object b;
    public final Object c;

    public iu3(kqb kqbVar) {
        this.a = (byte) 1;
        this.c = kqbVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        boolean z;
        xd6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        if (((kqb) this.c).k0 != null && ((String) this.b) != null && !vh9.b0().contains((String) this.b)) {
            z = true;
        } else {
            z = false;
        }
        findItem.setVisible(z);
    }

    @Override
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        a77 a77Var;
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((lu3) obj).H(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                kqb kqbVar = (kqb) obj;
                qbb qbbVar = kqbVar.m0;
                if (kqbVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (kqbVar.w() && kqbVar.a()) {
                            if (!kqbVar.B()) {
                                CharSequence q = kqbVar.q();
                                if (q != null) {
                                    hl.g(q);
                                }
                            }
                            kqbVar.t();
                            kqbVar.e(true);
                            s4f s4fVar = kqbVar.D;
                            if (s4fVar != null) {
                                s4fVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!kqbVar.I() && (r = kqbVar.r(kqbVar.W, false)) != null) {
                            kqbVar.u = 0;
                            kqbVar.v = r.length();
                            kqbVar.t();
                            kqbVar.v();
                            hl.r(qbbVar);
                            hl.d3(qbbVar);
                        }
                    } else if (itemId == 3) {
                        if (kqbVar.k0 != null) {
                            String language = xd6.D0().y.getLanguage();
                            ws wsVar = kqbVar.k0;
                            CharSequence q2 = kqbVar.q();
                            qbb qbbVar2 = new qbb(this, (byte) 19);
                            o oVar = wsVar.a;
                            p7c.R0(oVar.M, oVar.N, (String) this.b, language, q2, null, qbbVar2);
                        }
                        kqbVar.t();
                    } else if (itemId == 2131296504) {
                        if (kqbVar.w()) {
                            fqb fqbVar = kqbVar.W;
                            if (fqbVar instanceof fc2) {
                                a77Var = ((fc2) fqbVar).getMessageObject();
                            } else {
                                a77Var = null;
                            }
                            if (a77Var != null && kqbVar.q() != null) {
                                kqbVar.H(kqbVar.u, kqbVar.v, a77Var);
                                kqbVar.e(true);
                            }
                        }
                        kqbVar.t();
                    } else if (itemId == 16908320) {
                        kqbVar.C();
                        kqbVar.t();
                    } else if (itemId == 16908322) {
                        kqbVar.G();
                        kqbVar.t();
                    } else {
                        kqbVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((lu3) this.c).F();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, 16908321, 0, 17039361);
                menu.add(0, 2131296504, 1, xd6.M0(2131746159, null));
                menu.add(0, 3, 2, xd6.M0(2131743603, null));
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
                ((lu3) this.c).E();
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
        kqb kqbVar;
        fqb fqbVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(2131296504);
                if (findItem != null) {
                    findItem.setVisible(((kqb) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(16908321);
                if (findItem2 != null) {
                    findItem2.setVisible(((kqb) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(16908319);
                if (findItem3 != null && (fqbVar = (kqbVar = (kqb) this.c).W) != null) {
                    CharSequence r = kqbVar.r(fqbVar, false);
                    if (!((kqb) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((kqb) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        kqb kqbVar2 = (kqb) this.c;
                        if (!kqbVar2.Z && (kqbVar2.u > 0 || kqbVar2.v < r.length() - 1)) {
                            findItem3.setVisible(true);
                        } else {
                            findItem3.setVisible(false);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(16908320);
                if (findItem4 != null) {
                    findItem4.setVisible(((kqb) this.c) instanceof sl9);
                }
                MenuItem findItem5 = menu.findItem(16908322);
                if (findItem5 != null) {
                    kqb kqbVar3 = (kqb) this.c;
                    if (kqbVar3 instanceof sl9) {
                        try {
                            jqb jqbVar = kqbVar3.C;
                            if (jqbVar != null) {
                                context = jqbVar.getContext();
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
                kqb kqbVar4 = (kqb) this.c;
                if (kqbVar4.k0 != null && kqbVar4.q() != null) {
                    uve.b(((kqb) this.c).q().toString(), new wpb(this, menu), new wpb(this, menu), false);
                } else {
                    this.b = null;
                    b(menu);
                }
                return true;
        }
    }

    public iu3(lu3 lu3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = lu3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
