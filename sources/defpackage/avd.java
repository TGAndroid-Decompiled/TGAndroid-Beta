package defpackage;
public final class avd extends nvd {
    public final transient nvd r;

    public avd(nvd nvdVar) {
        super((byte) 4);
        this.r = nvdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        nvd nvdVar = this.r;
        hef.a(i, nvdVar.size());
        return nvdVar.get((nvdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        nvd nvdVar = this.r;
        int lastIndexOf = nvdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (nvdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        nvd nvdVar = this.r;
        int indexOf = nvdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (nvdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final nvd y() {
        return this.r;
    }

    @Override
    public final nvd subList(int i, int i2) {
        nvd nvdVar = this.r;
        hef.b(i, i2, nvdVar.size());
        return nvdVar.subList(nvdVar.size() - i2, nvdVar.size() - i).y();
    }
}
